package com.sqli.medicalmanagement.repository;

import com.sqli.medicalmanagement.domaine.entity.Antecedent;
import com.sqli.medicalmanagement.domaine.entity.Collaborateur;
import com.sqli.medicalmanagement.domaine.entity.DossierMedical;
import com.sqli.medicalmanagement.domaine.enums.Role;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE;MODE=MySQL",
        "spring.datasource.driverClassName=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=true",
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AntecedentRepositoryTest {

    @Autowired
    private AntecedentRepository antecedentRepository;

    @Autowired
    private DossierMedicalRepository dossierMedicalRepository;

    @Autowired
    private CollaborateurRepository collaborateurRepository;

    @Test
    void shouldSaveAndFindAntecedent() {
        // 1. Créer un Collaborateur (qui hérite de User)
        Collaborateur collaborateur = new Collaborateur();
        // Champs de la classe User (OBLIGATOIRES)
        collaborateur.setEmail("jean.dupont@email.com");   // L'identifiant unique
        collaborateur.setPassword("password123");
        collaborateur.setRole(Role.COLLABORATEUR);

        // Champs de la classe Collaborateur
        collaborateur.setNom("Dupont");
        collaborateur.setPrenom("Jean");
        collaborateur.setMatricule("EMP001");
        collaborateur.setDateEntree(LocalDate.now());
        collaborateur.setPoste("Développeur");
        collaborateur.setDepartement("IT");
        collaborateur.setTypeContrat("CDI");
        collaborateur.setVille("Casablanca");

        Collaborateur savedCollaborateur = collaborateurRepository.save(collaborateur);

        // 2. Créer un DossierMedical associé au Collaborateur
        DossierMedical dossierMedical = new DossierMedical();
        dossierMedical.setCollaborateur(savedCollaborateur);
        DossierMedical savedDossierMedical = dossierMedicalRepository.save(dossierMedical);

        // 3. Créer l'Antecedent avec ce DossierMedical
        Antecedent antecedent = new Antecedent();
        antecedent.setType("ALLERGIE");
        antecedent.setDescription("Allergie aux arachides");
        antecedent.setDossierMedical(savedDossierMedical);

        Antecedent saved = antecedentRepository.save(antecedent);

        // 4. Vérifications
        assertThat(saved.getId()).isNotNull();
        assertThat(antecedentRepository.findById(saved.getId())).isPresent();
    }
}