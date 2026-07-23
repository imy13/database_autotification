package com.sqli.medicalmanagement.service;

import com.sqli.medicalmanagement.domaine.entity.Admin;
import com.sqli.medicalmanagement.domaine.entity.Collaborateur;
import com.sqli.medicalmanagement.domaine.entity.Medecin;
import com.sqli.medicalmanagement.domaine.entity.Rh;
import com.sqli.medicalmanagement.domaine.entity.User;
import com.sqli.medicalmanagement.domaine.enums.Role;
import com.sqli.medicalmanagement.dto.UpdateUserRequest;
import com.sqli.medicalmanagement.dto.UserDto;
import com.sqli.medicalmanagement.exception.BusinessException;
import com.sqli.medicalmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityManager;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final EntityManager entityManager;

    @Transactional(readOnly = true)
    public List<UserDto> findAll() {
        return userRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserDto findById(Long id) {
        return userRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new BusinessException(404, "Utilisateur introuvable"));
    }

    @Transactional
    public UserDto update(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "Utilisateur introuvable"));

        if (!user.getEmail().equalsIgnoreCase(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(409, "Cet email est déjà utilisé");
        }

        String password = (request.getPassword() != null && !request.getPassword().isBlank())
                ? request.getPassword()
                : user.getPassword();

        if (user.getRole() != request.getRole()) {
            userRepository.delete(user);
            userRepository.flush();
            User recreated = createUser(
                    request.getRole(),
                    request.getEmail(),
                    request.getFirstName(),
                    request.getLastName(),
                    password
            );
            return toDto(userRepository.save(recreated));
        }

        if (user instanceof Medecin med) {
            if (request.getSpecialite() != null) med.setSpecialite(request.getSpecialite());
            if (request.getQualifications() != null) med.setQualifications(request.getQualifications());
            if (request.getExperience() != null) med.setExperience(request.getExperience());
            if (request.getSiteTravail() != null) med.setSiteTravail(request.getSiteTravail());
        }

        user.setPrenom(request.getFirstName());
        user.setNom(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(password);
        return toDto(userRepository.save(user));
    }

    @Transactional
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new BusinessException(404, "Utilisateur introuvable");
        }

        // Supprimer d'abord les entités dépendantes pour éviter l'erreur de contrainte de clé étrangère
        entityManager.createQuery("DELETE FROM Notification n WHERE n.user.id = :id")
                .setParameter("id", id).executeUpdate();

        // Pour éviter les problèmes liés aux proxies Hibernate, nous exécutons les suppressions inconditionnellement.
        
        entityManager.createQuery("DELETE FROM DemandeSpontanee d WHERE d.collaborateur.id = :id")
                .setParameter("id", id).executeUpdate();

        List<Long> dossierIds = entityManager.createQuery("SELECT d.id FROM DossierMedical d WHERE d.collaborateur.id = :id", Long.class)
                .setParameter("id", id).getResultList();
        for (Long dId : dossierIds) {
            entityManager.createQuery("DELETE FROM Antecedent a WHERE a.dossierMedical.id = :dId")
                    .setParameter("dId", dId).executeUpdate();
            entityManager.createQuery("DELETE FROM DocumentMedical doc WHERE doc.dossierMedical.id = :dId")
                    .setParameter("dId", dId).executeUpdate();
            entityManager.createQuery("DELETE FROM DossierMedical d WHERE d.id = :dId")
                    .setParameter("dId", dId).executeUpdate();
        }

        List<Long> visiteIds = entityManager.createQuery("SELECT v.id FROM Visite v WHERE v.collaborateur.id = :id OR v.medecin.id = :id", Long.class)
                .setParameter("id", id).getResultList();
        for (Long vId : visiteIds) {
            entityManager.createQuery("DELETE FROM Prescription p WHERE p.visite.id = :vId")
                    .setParameter("vId", vId).executeUpdate();
            entityManager.createQuery("DELETE FROM Visite v WHERE v.id = :vId")
                    .setParameter("vId", vId).executeUpdate();
        }
        
        entityManager.createQuery("DELETE FROM Creneau c WHERE c.medecin.id = :id")
                .setParameter("id", id).executeUpdate();

        userRepository.deleteById(id);
    }

    public User createUser(Role role, String email, String prenom, String nom, String password) {
        return switch (role) {
            case ADMIN -> new Admin(email, prenom, nom, password);
            case RH -> new Rh(email, prenom, nom, password);
            case MEDECIN -> new Medecin(email, prenom, nom, password);
            case COLLABORATEUR -> new Collaborateur(email, prenom, nom, password);
        };
    }

    private UserDto toDto(User user) {
        UserDto.UserDtoBuilder builder = UserDto.builder()
                .id(user.getId())
                .firstName(user.getPrenom())
                .lastName(user.getNom())
                .email(user.getEmail())
                .role(user.getRole())
                .enabled(true);

        if (user instanceof Collaborateur collaborateur) {
            builder
                    .job(collaborateur.getPoste())
                    .city(collaborateur.getVille())
                    .matricule(collaborateur.getMatricule())
                    .department(collaborateur.getDepartement())
                    .joinDate(collaborateur.getDateEntree())
                    .contractType(collaborateur.getTypeContrat())
                    .lastVisitDate(collaborateur.getDerniereVisiteDate())
                    .nextVisit(collaborateur.getProchaineVisite())
                    .aptitude(collaborateur.getAptitude());
        } else if (user instanceof Medecin medecin) {
            builder
                    .specialite(medecin.getSpecialite())
                    .qualifications(medecin.getQualifications())
                    .experience(medecin.getExperience())
                    .siteTravail(medecin.getSiteTravail());
        }

        return builder.build();
    }

}
