package com.sqli.medicalmanagement.domaine.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "demandes_spontanees")
@Getter
@Setter
@NoArgsConstructor
public class DemandeSpontanee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collaborateur_id", nullable = false)
    private Collaborateur collaborateur;

    private String motif;
    
    @Column(length = 1000)
    private String description;
    
    private LocalDate date;
    
    // "En attente" | "Acceptée" | "Refusée"
    private String status;

    private String refusalReason;

    // Pièce jointe optionnelle
    private String attachmentUrl;

    public DemandeSpontanee(Collaborateur collaborateur, String motif, String description, LocalDate date, String status) {
        this.collaborateur = collaborateur;
        this.motif = motif;
        this.description = description;
        this.date = date;
        this.status = status;
    }
}
