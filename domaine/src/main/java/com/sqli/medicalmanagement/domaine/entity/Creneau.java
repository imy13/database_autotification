package com.sqli.medicalmanagement.domaine.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "creneaux")
@Getter
@Setter
@NoArgsConstructor
public class Creneau {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Medecin medecin;

    private LocalDate date;
    private LocalTime time;
    private boolean available;

    public Creneau(Medecin medecin, LocalDate date, LocalTime time, boolean available) {
        this.medecin = medecin;
        this.date = date;
        this.time = time;
        this.available = available;
    }
}
