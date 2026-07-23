package com.sqli.medicalmanagement.service;

import com.sqli.medicalmanagement.domaine.entity.*;
import com.sqli.medicalmanagement.dto.*;
import com.sqli.medicalmanagement.exception.BusinessException;
import com.sqli.medicalmanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalService {

    private final VisiteRepository visiteRepository;
    private final CreneauRepository creneauRepository;
    private final DemandeSpontaneeRepository demandeSpontaneeRepository;
    private final DossierMedicalRepository dossierMedicalRepository;
    private final CollaborateurRepository collaborateurRepository;
    private final MedecinRepository medecinRepository;
    private final NotificationService notificationService;
    private final PrescriptionRepository prescriptionRepository;
    private final DocumentMedicalRepository documentMedicalRepository;
    private final FileStorageService fileStorageService;

    @Transactional(readOnly = true)
    public List<VisiteDto> getAllVisites() {
        return visiteRepository.findAll().stream().map(this::toVisiteDto).toList();
    }

    @Transactional(readOnly = true)
    public List<VisiteDto> getVisitesByCollaborateur(Long collaborateurId) {
        return visiteRepository.findAll().stream()
                .filter(v -> v.getCollaborateur().getId().equals(collaborateurId))
                .map(this::toVisiteDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CreneauDto> getAllCreneaux() {
        return creneauRepository.findAll().stream().map(this::toCreneauDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CreneauDto> getCreneauxDisponibles() {
        return creneauRepository.findAll().stream()
                .filter(Creneau::isAvailable)
                .map(this::toCreneauDto).toList();
    }

    @Transactional
    public CreneauDto createCreneau(CreneauDto dto) {
        Creneau creneau = new Creneau();
        if (dto.getMedecinId() != null) {
            Medecin medecin = medecinRepository.findById(dto.getMedecinId())
                    .orElseThrow(() -> new BusinessException(400, "Medecin non trouvé"));
            creneau.setMedecin(medecin);
        }
        creneau.setDate(dto.getDate());
        creneau.setTime(dto.getTime());
        creneau.setAvailable(dto.isAvailable());
        return toCreneauDto(creneauRepository.save(creneau));
    }

    @Transactional
    public VisiteDto reserverCreneau(Long creneauId, Long collaborateurId) {
        Creneau creneau = creneauRepository.findById(creneauId)
                .orElseThrow(() -> new BusinessException(400, "Créneau non trouvé"));
        if (!creneau.isAvailable()) {
            throw new BusinessException(400, "Ce créneau n'est plus disponible");
        }
        
        Collaborateur collaborateur = collaborateurRepository.findById(collaborateurId)
                .orElseThrow(() -> new BusinessException(400, "Collaborateur non trouvé"));
        
        creneau.setAvailable(false);
        creneauRepository.save(creneau);
        
        Visite visite = new Visite(collaborateur, creneau.getMedecin(), creneau.getDate(), creneau.getTime(), "Planifiée");
        visite = visiteRepository.save(visite);
        
        notificationService.createNotification(collaborateur, "info", "Créneau réservé", "Votre créneau du " + creneau.getDate() + " à " + creneau.getTime() + " a été réservé avec succès.");
        return toVisiteDto(visite);
    }

    @Transactional
    public CreneauDto updateCreneau(Long id, CreneauDto dto) {
        Creneau creneau = creneauRepository.findById(id)
                .orElseThrow(() -> new BusinessException(400, "Créneau non trouvé"));
        if (dto.getMedecinId() != null) {
            Medecin medecin = medecinRepository.findById(dto.getMedecinId())
                    .orElseThrow(() -> new BusinessException(400, "Medecin non trouvé"));
            creneau.setMedecin(medecin);
        }
        if (dto.getDate() != null) creneau.setDate(dto.getDate());
        if (dto.getTime() != null) creneau.setTime(dto.getTime());
        creneau.setAvailable(dto.isAvailable());
        return toCreneauDto(creneauRepository.save(creneau));
    }

    @Transactional
    public void deleteCreneau(Long id) {
        creneauRepository.deleteById(id);
    }

    @Transactional
    public VisiteDto createVisite(VisiteDto dto) {
        // Règle métier : la visite doit être réservée au moins 24h à l'avance
        if (dto.getDate() != null && dto.getDate().isBefore(LocalDate.now().plusDays(1))) {
            throw new BusinessException(400, "Une visite doit être réservée au moins 24 heures à l'avance.");
        }

        Collaborateur collaborateur = collaborateurRepository.findById(dto.getCollaborateurId())
                .orElseThrow(() -> new BusinessException(400, "Collaborateur non trouvé"));
        
        Medecin medecin = null;
        if (dto.getMedecinId() != null) {
            medecin = medecinRepository.findById(dto.getMedecinId())
                    .orElse(null);
        } else if (dto.getDoctorName() != null && !dto.getDoctorName().isEmpty()) {
            medecin = medecinRepository.findAll().stream()
                .filter(m -> (m.getPrenom() + " " + m.getNom()).contains(dto.getDoctorName().replace("Dr. ", "").trim()))
                .findFirst()
                .orElse(null);
        }

        if (medecin != null && dto.getDate() != null && dto.getTime() != null) {
            boolean isBooked = visiteRepository.existsByMedecinIdAndDateAndTimeAndStatusNot(medecin.getId(), dto.getDate(), dto.getTime(), "Annulée");
            if (isBooked) {
                throw new BusinessException(400, "Le médecin est déjà réservé pour ce créneau.");
            }
        }

        Visite visite = new Visite();
        visite.setCollaborateur(collaborateur);
        visite.setMedecin(medecin);
        visite.setDate(dto.getDate());
        visite.setTime(dto.getTime());
        visite.setStatus(dto.getStatus() != null ? dto.getStatus() : "Planifiée");
        visite.setObservations(dto.getObservations());
        
        Visite saved = visiteRepository.save(visite);
        
        notificationService.createNotification(
            collaborateur, 
            "convocation_sent", 
            "Nouvelle visite planifiée", 
            "Une visite a été planifiée le " + visite.getDate()
        );
        
        return toVisiteDto(saved);
    }

    @Transactional
    public VisiteDto updateVisite(Long id, VisiteDto dto) {
        Visite visite = visiteRepository.findById(id)
                .orElseThrow(() -> new BusinessException(400, "Visite non trouvée"));
        
        if (dto.getMedecinId() != null) {
            Medecin medecin = medecinRepository.findById(dto.getMedecinId()).orElse(null);
            visite.setMedecin(medecin);
        } else if (dto.getDoctorName() != null && !dto.getDoctorName().isEmpty()) {
            Medecin medecin = medecinRepository.findAll().stream()
                .filter(m -> (m.getPrenom() + " " + m.getNom()).contains(dto.getDoctorName().replace("Dr. ", "").trim()))
                .findFirst()
                .orElse(null);
            visite.setMedecin(medecin);
        }
        
        Medecin finalMedecin = visite.getMedecin();
        LocalDate finalDate = dto.getDate() != null ? dto.getDate() : visite.getDate();
        LocalTime finalTime = dto.getTime() != null ? dto.getTime() : visite.getTime();
        
        if (finalMedecin != null && finalDate != null && finalTime != null) {
            boolean isBooked = visiteRepository.findAll().stream()
                .anyMatch(v -> v.getMedecin() != null 
                            && v.getMedecin().getId().equals(finalMedecin.getId())
                            && v.getDate().equals(finalDate)
                            && v.getTime().equals(finalTime)
                            && !"Annulée".equals(v.getStatus())
                            && !v.getId().equals(id));
            if (isBooked) {
                throw new BusinessException(400, "Le médecin est déjà réservé pour ce créneau.");
            }
        }
        
        // Règle métier : si la date est modifiée, elle doit être au moins 24h à l'avance
        if (dto.getDate() != null && dto.getDate().isBefore(LocalDate.now().plusDays(1))) {
            throw new BusinessException(400, "Une visite doit être réservée au moins 24 heures à l'avance.");
        }

        if (dto.getDate() != null) visite.setDate(dto.getDate());
        if (dto.getTime() != null) visite.setTime(dto.getTime());
        
        if (dto.getAptitude() != null) {
            Collaborateur collab = visite.getCollaborateur();
            collab.setAptitude(dto.getAptitude());
            collaborateurRepository.save(collab);
        }
        
        if (dto.getStatus() != null) {
            visite.setStatus(dto.getStatus());
            if ("Terminée".equals(dto.getStatus())) {
                Collaborateur collab = visite.getCollaborateur();
                collab.setDerniereVisiteDate(visite.getDate());
                collaborateurRepository.save(collab);
            }
        }
        if (dto.getObservations() != null) visite.setObservations(dto.getObservations());

        Visite saved = visiteRepository.save(visite);
        return toVisiteDto(saved);
    }

    @Transactional
    public void deleteVisite(Long id) {
        Visite visite = visiteRepository.findById(id)
                .orElseThrow(() -> new BusinessException(400, "Visite non trouvée"));
        
        notificationService.createNotification(
            visite.getCollaborateur(), 
            "info", 
            "Visite annulée", 
            "Votre visite médicale du " + visite.getDate() + " a été annulée."
        );
        
        visiteRepository.delete(visite);
    }

    @Transactional
    public DemandeSpontaneeDto createDemande(DemandeSpontaneeDto dto) {
        Collaborateur collab = collaborateurRepository.findById(dto.getCollaborateurId())
                .orElseThrow(() -> new BusinessException(400, "Collaborateur non trouvé"));
        DemandeSpontanee demande = new DemandeSpontanee(collab, dto.getMotif(), dto.getDescription(), LocalDate.now(), "En attente");
        demande.setAttachmentUrl(dto.getAttachmentUrl());
        return toDemandeDto(demandeSpontaneeRepository.save(demande));
    }
    
    @Transactional(readOnly = true)
    public List<DemandeSpontaneeDto> getDemandesByCollaborateur(Long id) {
        return demandeSpontaneeRepository.findAll().stream()
                .filter(d -> d.getCollaborateur().getId().equals(id))
                .map(this::toDemandeDto).toList();
    }

    @Transactional(readOnly = true)
    public List<DemandeSpontaneeDto> getAllDemandes() {
        return demandeSpontaneeRepository.findAll().stream().map(this::toDemandeDto).toList();
    }

    @Transactional
    public void acceptDemande(Long id, VisiteDto visiteDto) {
        DemandeSpontanee demande = demandeSpontaneeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(400, "Demande non trouvée"));
        
        demande.setStatus("Acceptée");
        demandeSpontaneeRepository.save(demande);
        
        visiteDto.setCollaborateurId(demande.getCollaborateur().getId());
        createVisite(visiteDto);
    }

    @Transactional
    public void refuseDemande(Long id, String reason) {
        DemandeSpontanee demande = demandeSpontaneeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(400, "Demande non trouvée"));
        
        demande.setStatus("Refusée");
        demande.setRefusalReason(reason);
        demandeSpontaneeRepository.save(demande);
        
        notificationService.createNotification(
            demande.getCollaborateur(), 
            "info", 
            "Demande spontanée refusée", 
            "Votre demande spontanée a été refusée. Motif : " + reason
        );
    }

    @Transactional(readOnly = true)
    public DossierMedicalDto getDossierByCollaborateurId(Long collabId) {
        return dossierMedicalRepository.findAll().stream()
                .filter(d -> d.getCollaborateur().getId().equals(collabId))
                .findFirst()
                .map(this::toDossierDto)
                .orElse(null);
    }
    
    @Transactional
    public PrescriptionDto addPrescription(Long visiteId, PrescriptionDto dto) {
        Visite visite = visiteRepository.findById(visiteId)
                .orElseThrow(() -> new BusinessException(400, "Visite non trouvée"));
        Prescription p = new Prescription(visite, dto.getMedicament(), dto.getPosologie(), dto.getDuree());
        p = prescriptionRepository.save(p);
        PrescriptionDto result = new PrescriptionDto();
        result.setId(p.getId());
        result.setVisiteId(visite.getId());
        result.setMedicament(p.getMedicament());
        result.setPosologie(p.getPosologie());
        result.setDuree(p.getDuree());
        return result;
    }
    
    @Transactional(readOnly = true)
    public List<PrescriptionDto> getPrescriptionsByVisite(Long visiteId) {
        return prescriptionRepository.findAll().stream()
                .filter(p -> p.getVisite().getId().equals(visiteId))
                .map(p -> {
                    PrescriptionDto dto = new PrescriptionDto();
                    dto.setId(p.getId());
                    dto.setVisiteId(p.getVisite().getId());
                    dto.setMedicament(p.getMedicament());
                    dto.setPosologie(p.getPosologie());
                    dto.setDuree(p.getDuree());
                    return dto;
                }).toList();
    }
    
    @Transactional
    public void deletePrescription(Long id) {
        prescriptionRepository.deleteById(id);
    }
    
    @Transactional
    public DocumentMedicalDto uploadDocument(Long dossierId, String name, String type, MultipartFile file) throws IOException {
        DossierMedical dossier = dossierMedicalRepository.findById(dossierId)
                .orElseThrow(() -> new BusinessException(400, "Dossier non trouvé"));
        
        String filename = fileStorageService.storeFile(file);
        
        DocumentMedical doc = new DocumentMedical();
        doc.setDossierMedical(dossier);
        doc.setName(name != null ? name : file.getOriginalFilename());
        doc.setType(type);
        doc.setDate(LocalDate.now());
        doc.setUrl(filename);
        
        doc = documentMedicalRepository.save(doc);
        
        DocumentMedicalDto dto = new DocumentMedicalDto();
        dto.setId(doc.getId());
        dto.setName(doc.getName());
        dto.setType(doc.getType());
        dto.setDate(doc.getDate());
        dto.setUrl("/api/dossiers/documents/" + doc.getId() + "/download");
        return dto;
    }
    
    @Transactional(readOnly = true)
    public List<DocumentMedicalDto> getDocuments(Long dossierId) {
        return documentMedicalRepository.findAll().stream()
                .filter(d -> d.getDossierMedical().getId().equals(dossierId))
                .map(d -> {
                    DocumentMedicalDto dto = new DocumentMedicalDto();
                    dto.setId(d.getId());
                    dto.setName(d.getName());
                    dto.setType(d.getType());
                    dto.setDate(d.getDate());
                    dto.setUrl("/api/dossiers/documents/" + d.getId() + "/download");
                    return dto;
                }).toList();
    }
    
    @Transactional
    public void deleteDocument(Long id) {
        DocumentMedical doc = documentMedicalRepository.findById(id).orElse(null);
        if (doc != null) {
            try {
                fileStorageService.deleteFile(doc.getUrl());
            } catch (IOException e) {
            }
            documentMedicalRepository.delete(doc);
        }
    }
    
    public byte[] downloadDocument(Long id) throws IOException {
        DocumentMedical doc = documentMedicalRepository.findById(id)
                .orElseThrow(() -> new BusinessException(400, "Document non trouvé"));
        return fileStorageService.loadFileAsBytes(doc.getUrl());
    }
    
    public byte[] downloadFile(String filename) throws IOException {
        return fileStorageService.loadFileAsBytes(filename);
    }
    
    public byte[] generateAttestation(Long visiteId) {
        Visite visite = visiteRepository.findById(visiteId)
                .orElseThrow(() -> new BusinessException(400, "Visite non trouvée"));
                
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            Document document = new Document();
            PdfWriter.getInstance(document, baos);
            document.open();
            
            document.add(new Paragraph("ATTESTATION MEDICALE D'APTITUDE"));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Je soussigné, " + (visite.getMedecin() != null ? "Dr. " + visite.getMedecin().getNom() : "Médecin du travail") + ", certifie avoir examiné ce jour :"));
            document.add(new Paragraph("M/Mme : " + visite.getCollaborateur().getPrenom() + " " + visite.getCollaborateur().getNom()));
            document.add(new Paragraph("Date de la visite : " + visite.getDate()));
            document.add(new Paragraph("Aptitude : " + visite.getCollaborateur().getAptitude()));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Fait pour valoir ce que de droit."));
            
            document.close();
            return baos.toByteArray();
        } catch (Exception e) {
            throw new BusinessException(500, "Erreur lors de la génération de l'attestation PDF");
        }
    }

    private VisiteDto toVisiteDto(Visite visite) {
        VisiteDto dto = new VisiteDto();
        dto.setId(visite.getId());
        dto.setCollaborateurId(visite.getCollaborateur().getId());
        dto.setCollaborateurName(visite.getCollaborateur().getPrenom() + " " + visite.getCollaborateur().getNom());
        dto.setCollaborateurEmail(visite.getCollaborateur().getEmail());
        if (visite.getMedecin() != null) {
            dto.setMedecinId(visite.getMedecin().getId());
            dto.setDoctorName("Dr. " + visite.getMedecin().getPrenom() + " " + visite.getMedecin().getNom());
        }
        dto.setDate(visite.getDate());
        dto.setTime(visite.getTime());
        dto.setStatus(visite.getStatus());
        dto.setObservations(visite.getObservations());
        dto.setAptitude(visite.getCollaborateur().getAptitude());
        dto.setPrescriptions(getPrescriptionsByVisite(visite.getId()));
        return dto;
    }

    private CreneauDto toCreneauDto(Creneau creneau) {
        CreneauDto dto = new CreneauDto();
        dto.setId(creneau.getId());
        dto.setMedecinId(creneau.getMedecin().getId());
        dto.setDoctorName("Dr. " + creneau.getMedecin().getPrenom() + " " + creneau.getMedecin().getNom());
        dto.setDate(creneau.getDate());
        dto.setTime(creneau.getTime());
        dto.setAvailable(creneau.isAvailable());
        return dto;
    }

    private DemandeSpontaneeDto toDemandeDto(DemandeSpontanee demande) {
        DemandeSpontaneeDto dto = new DemandeSpontaneeDto();
        dto.setId(demande.getId());
        dto.setCollaborateurId(demande.getCollaborateur().getId());
        dto.setCollaborateurName(demande.getCollaborateur().getPrenom() + " " + demande.getCollaborateur().getNom());
        dto.setCollaborateurEmail(demande.getCollaborateur().getEmail());
        dto.setMotif(demande.getMotif());
        dto.setDescription(demande.getDescription());
        dto.setDate(demande.getDate());
        dto.setStatus(demande.getStatus());
        dto.setRefusalReason(demande.getRefusalReason());
        dto.setAttachmentUrl(demande.getAttachmentUrl());
        return dto;
    }

    private DossierMedicalDto toDossierDto(DossierMedical dossier) {
        DossierMedicalDto dto = new DossierMedicalDto();
        dto.setId(dossier.getId());
        dto.setCollaborateurId(dossier.getCollaborateur().getId());
        
        dto.setAntecedents(dossier.getAntecedents().stream().map(a -> {
            AntecedentDto aDto = new AntecedentDto();
            aDto.setId(a.getId());
            aDto.setType(a.getType());
            aDto.setDescription(a.getDescription());
            aDto.setDate(a.getDate());
            return aDto;
        }).toList());

        dto.setDocuments(getDocuments(dossier.getId()));
        
        return dto;
    }
}
