package com.sqli.medicalmanagement.dto;

import com.sqli.medicalmanagement.domaine.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
@AllArgsConstructor
public class UserDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
    private boolean enabled;

    // Profil collaborateur (null pour les autres rôles)
    private String job;
    private String city;
    private String matricule;
    private String department;
    private LocalDate joinDate;
    private String contractType;
    private LocalDate lastVisitDate;
    private LocalDate nextVisit;
    private String aptitude;

    // Profil médecin
    private String specialite;
    private String qualifications;
    private Integer experience;
    private String siteTravail;
}
