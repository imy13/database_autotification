package com.sqli.medicalmanagement.domaine.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "visites")
@Getter
@Setter
@NoArgsConstructor
public class Visite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collaborateur_id", nullable = false)
    private Collaborateur collaborateur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medecin_id")
    private Medecin medecin;

    private LocalDate date;
    private LocalTime time;
    
    // "Planifiée" | "En cours" | "Terminée" | "Absent"
    private String status;

    @Column(length = 1000)
    private String observations;

    public Visite(Collaborateur collaborateur, Medecin medecin, LocalDate date, LocalTime time, String status) {
        this.collaborateur = collaborateur;
        this.medecin = medecin;
        this.date = date;
        this.time = time;
        this.status = status;
    }
}
