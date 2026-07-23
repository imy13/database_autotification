package com.sqli.medicalmanagement.dto;

import com.sqli.medicalmanagement.domaine.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    @Email
    private String email;

    @NotNull
    private Role role;

    private Boolean enabled;

    private String password;

    private String specialite;
    private String qualifications;
    private Integer experience;
    private String siteTravail;
}
