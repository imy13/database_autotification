package com.sqli.medicalmanagement.domaine.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "documents_medicaux")
@Getter
@Setter
@NoArgsConstructor
public class DocumentMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dossier_medical_id", nullable = false)
    private DossierMedical dossierMedical;

    private String name;
    
    // ex: "Ordonnance", "Analyse", "Radio", "Attestation"
    private String type;
    
    private LocalDate date;
    private String url;

    public DocumentMedical(DossierMedical dossierMedical, String name, String type, LocalDate date, String url) {
        this.dossierMedical = dossierMedical;
        this.name = name;
        this.type = type;
        this.date = date;
        this.url = url;
    }
}
