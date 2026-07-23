package com.sqli.medicalmanagement.domaine.entity;

import com.sqli.medicalmanagement.domaine.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "rh")
@Getter
@Setter
@NoArgsConstructor
public class Rh extends User {

    public Rh(String email, String prenom, String nom, String password) {
        setEmail(email);
        setPrenom(prenom);
        setNom(nom);
        setPassword(password);
        setRole(Role.RH);
    }
}
