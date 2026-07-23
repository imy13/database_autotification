package com.sqli.medicalmanagement.auth.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sqli.medicalmanagement.auth.dto.LoginRequest;
import com.sqli.medicalmanagement.auth.dto.LoginResponse;
import com.sqli.medicalmanagement.auth.dto.RegisterRequest;
import com.sqli.medicalmanagement.auth.dto.UserResponse;
import com.sqli.medicalmanagement.auth.service.AuthService;
import com.sqli.medicalmanagement.domaine.enums.Role;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@ActiveProfiles("test")
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;

    // ⚠️ ATTENTION : Vérifie l'URL exacte dans AuthController (voir Étape 6)
    private final String BASE_URL = "/api/auth";

    @Test
    void shouldLoginAndReturn200() throws Exception {
        LoginRequest request = LoginRequest.builder()
                .email("test@email.com")
                .password("password123")
                .build();

        UserResponse userResponse = UserResponse.builder()
                .id(1L)
                .email("test@email.com")
                .prenom("Jean")
                .nom("Dupont")
                .role(Role.COLLABORATEUR)
                .build();

        LoginResponse loginResponse = LoginResponse.builder()
                .access_token("fake-jwt-token")
                .token_type("Bearer")
                .expires_in(7200)
                .user(userResponse)
                .build();

        when(authService.login(any(LoginRequest.class))).thenReturn(loginResponse);

        mockMvc.perform(post(BASE_URL + "/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.access_token").value("fake-jwt-token"))
                .andExpect(jsonPath("$.user.email").value("test@email.com"));
    }

    @Test
    void shouldReturn401WhenLoginFails() throws Exception {
        LoginRequest request = LoginRequest.builder()
                .email("wrong@email.com")
                .password("wrong")
                .build();

        when(authService.login(any(LoginRequest.class)))
                .thenThrow(new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect"));

        mockMvc.perform(post(BASE_URL + "/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void shouldRegisterAndReturn200() throws Exception {
        RegisterRequest request = RegisterRequest.builder()
                .email("new@email.com")
                .password("password123")
                .firstName("Marie")
                .lastName("Durand")
                .role(Role.COLLABORATEUR)
                .build();

        UserResponse response = UserResponse.builder()
                .id(2L)
                .email("new@email.com")
                .prenom("Marie")
                .nom("Durand")
                .role(Role.COLLABORATEUR)
                .build();

        when(authService.register(any(RegisterRequest.class))).thenReturn(response);

        mockMvc.perform(post(BASE_URL + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("new@email.com"))
                .andExpect(jsonPath("$.role").value("COLLABORATEUR"));
    }

    @Test
    void shouldReturn409WhenEmailAlreadyExists() throws Exception {
        RegisterRequest request = RegisterRequest.builder()
                .email("existing@email.com")
                .password("password123")
                .firstName("Jean")
                .lastName("Dupont")
                .role(Role.COLLABORATEUR)
                .build();

        when(authService.register(any(RegisterRequest.class)))
                .thenThrow(new ResponseStatusException(HttpStatus.CONFLICT, "Cet email est déjà utilisé"));

        mockMvc.perform(post(BASE_URL + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict());
    }
}