package com.sqli.medicalmanagement.domaine.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "antecedents")
@Getter
@Setter
@NoArgsConstructor
public class Antecedent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dossier_medical_id", nullable = false)
    private DossierMedical dossierMedical;

    // ex: "Allergie", "Chirurgie", "Maladie chronique"
    private String type;

    private String description;
    private LocalDate date;

    public Antecedent(DossierMedical dossierMedical, String type, String description, LocalDate date) {
        this.dossierMedical = dossierMedical;
        this.type = type;
        this.description = description;
        this.date = date;
    }
}
