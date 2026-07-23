package com.sqli.medicalmanagement.auth.dto;

import com.sqli.medicalmanagement.domaine.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String email;
    private String prenom;
    private String nom;
    private Role role;
}
