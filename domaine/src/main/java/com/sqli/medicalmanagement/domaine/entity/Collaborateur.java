package com.sqli.medicalmanagement.domaine.entity;

import com.sqli.medicalmanagement.domaine.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "collaborateur")
@Getter
@Setter
@NoArgsConstructor
public class Collaborateur extends User {

    private String poste;

    private String ville;

    @Column(unique = true)
    private String matricule;

    private String departement;

    private LocalDate dateEntree;

    private String typeContrat;

    private LocalDate derniereVisiteDate;

    private LocalDate prochaineVisite;

    private String aptitude;

    public Collaborateur(String email, String prenom, String nom, String password) {
        setEmail(email);
        setPrenom(prenom);
        setNom(nom);
        setPassword(password);
        setRole(Role.COLLABORATEUR);
    }
}
