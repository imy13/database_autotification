package com.sqli.medicalmanagement.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class LoginResponse {

    private String access_token;
    private String token_type;
    private long expires_in;
    private UserResponse user;
}
