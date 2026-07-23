package com.sqli.medicalmanagement.domaine.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@NoArgsConstructor
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visite_id", nullable = false)
    private Visite visite;

    private String medicament;
    private String posologie;
    private String duree;

    public Prescription(Visite visite, String medicament, String posologie, String duree) {
        this.visite = visite;
        this.medicament = medicament;
        this.posologie = posologie;
        this.duree = duree;
    }
}
