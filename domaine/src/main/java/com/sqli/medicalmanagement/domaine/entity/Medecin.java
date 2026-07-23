package com.sqli.medicalmanagement.domaine.entity;

import com.sqli.medicalmanagement.domaine.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "medecin")
@Getter
@Setter
@NoArgsConstructor
public class Medecin extends User {

    private String specialite;
    private String qualifications;
    private Integer experience;
    private String siteTravail;

    public Medecin(String email, String prenom, String nom, String password) {
        setEmail(email);
        setPrenom(prenom);
        setNom(nom);
        setPassword(password);
        setRole(Role.MEDECIN);
    }
}
