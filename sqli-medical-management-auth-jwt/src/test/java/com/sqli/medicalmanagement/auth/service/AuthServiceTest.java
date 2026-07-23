package com.sqli.medicalmanagement.auth.service;

import com.sqli.medicalmanagement.auth.dto.LoginRequest;
import com.sqli.medicalmanagement.auth.dto.LoginResponse;
import com.sqli.medicalmanagement.auth.dto.RegisterRequest;
import com.sqli.medicalmanagement.auth.dto.UserResponse;
import com.sqli.medicalmanagement.domaine.entity.Collaborateur;
import com.sqli.medicalmanagement.domaine.entity.User;
import com.sqli.medicalmanagement.domaine.enums.Role;
import com.sqli.medicalmanagement.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class AuthServiceTest {

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService;

    @Autowired
    private AuthService authService;

    // ========== TESTS POUR LA MÉTHODE LOGIN ==========

    @Test
    void shouldLoginSuccessfully() {
        // GIVEN : un utilisateur existe en base
        String email = "jean.dupont@email.com";
        String password = "password123";
        User user = new Collaborateur();
        user.setId(1L);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(Role.COLLABORATEUR);
        user.setNom("Dupont");
        user.setPrenom("Jean");

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(jwtService.generateToken(user)).thenReturn("fake-jwt-token");

        LoginRequest request = LoginRequest.builder()
                .email(email)
                .password(password)
                .build();

        // WHEN
        LoginResponse response = authService.login(request);

        // THEN
        assertThat(response).isNotNull();
        assertThat(response.getAccess_token()).isEqualTo("fake-jwt-token");
        assertThat(response.getToken_type()).isEqualTo("Bearer");
        assertThat(response.getUser().getEmail()).isEqualTo(email);
        assertThat(response.getUser().getRole()).isEqualTo(Role.COLLABORATEUR);

        verify(userRepository).findByEmail(email);
        verify(jwtService).generateToken(user);
    }

    @Test
    void shouldThrowExceptionWhenEmailNotFound() {
        // GIVEN : l'email n'existe pas en base
        String email = "inexistant@email.com";
        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        LoginRequest request = LoginRequest.builder()
                .email(email)
                .password("password123")
                .build();

        // WHEN / THEN : on s'attend à une exception 401
        assertThatThrownBy(() -> authService.login(request))
                .isInstanceOf(ResponseStatusException.class)
                .satisfies(ex -> {
                    ResponseStatusException e = (ResponseStatusException) ex;
                    assertThat(e.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
                    assertThat(e.getReason()).isEqualTo("Email ou mot de passe incorrect");
                });
    }

    @Test
    void shouldThrowExceptionWhenPasswordIncorrect() {
        // GIVEN : un utilisateur existe mais le mot de passe ne correspond pas
        String email = "jean.dupont@email.com";
        String password = "password123";
        User user = new Collaborateur();
        user.setEmail(email);
        user.setPassword("autre-mot-de-passe");  // mot de passe différent

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));

        LoginRequest request = LoginRequest.builder()
                .email(email)
                .password(password)
                .build();

        // WHEN / THEN
        assertThatThrownBy(() -> authService.login(request))
                .isInstanceOf(ResponseStatusException.class)
                .satisfies(ex -> {
                    ResponseStatusException e = (ResponseStatusException) ex;
                    assertThat(e.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
                    assertThat(e.getReason()).isEqualTo("Email ou mot de passe incorrect");
                });
    }

    // ========== TESTS POUR LA MÉTHODE REGISTER ==========

    @Test
    void shouldRegisterCollaborateurSuccessfully() {
        // GIVEN : un email libre
        String email = "newuser@email.com";
        String password = "password123";
        String prenom = "Marie";
        String nom = "Dupont";

        when(userRepository.existsByEmail(email)).thenReturn(false);

        // On simule la sauvegarde : on retourne un utilisateur avec un ID
        Collaborateur savedUser = new Collaborateur();
        savedUser.setId(2L);
        savedUser.setEmail(email);
        savedUser.setPassword(password);
        savedUser.setPrenom(prenom);
        savedUser.setNom(nom);
        savedUser.setRole(Role.COLLABORATEUR);

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        RegisterRequest request = RegisterRequest.builder()
                .email(email)
                .password(password)
                .firstName(prenom)
                .lastName(nom)
                .role(Role.COLLABORATEUR)
                .build();

        // WHEN
        UserResponse response = authService.register(request);

        // THEN
        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(2L);
        assertThat(response.getEmail()).isEqualTo(email);
        assertThat(response.getPrenom()).isEqualTo(prenom);
        assertThat(response.getNom()).isEqualTo(nom);
        assertThat(response.getRole()).isEqualTo(Role.COLLABORATEUR);

        verify(userRepository).existsByEmail(email);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void shouldRegisterAdminSuccessfully() {
        // GIVEN
        String email = "admin@email.com";
        when(userRepository.existsByEmail(email)).thenReturn(false);

        Admin savedUser = new Admin();
        savedUser.setId(3L);
        savedUser.setEmail(email);
        savedUser.setPassword("password123");
        savedUser.setPrenom("Jean");
        savedUser.setNom("Admin");
        savedUser.setRole(Role.ADMIN);

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        RegisterRequest request = RegisterRequest.builder()
                .email(email)
                .password("password123")
                .firstName("Jean")
                .lastName("Admin")
                .role(Role.ADMIN)
                .build();

        // WHEN
        UserResponse response = authService.register(request);

        // THEN
        assertThat(response).isNotNull();
        assertThat(response.getRole()).isEqualTo(Role.ADMIN);
        assertThat(response.getEmail()).isEqualTo(email);
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {
        // GIVEN : l'email existe déjà en base
        String email = "existing@email.com";
        when(userRepository.existsByEmail(email)).thenReturn(true);

        RegisterRequest request = RegisterRequest.builder()
                .email(email)
                .password("password123")
                .firstName("Jean")
                .lastName("Dupont")
                .role(Role.COLLABORATEUR)
                .build();

        // WHEN / THEN
        assertThatThrownBy(() -> authService.register(request))
                .isInstanceOf(ResponseStatusException.class)
                .satisfies(ex -> {
                    ResponseStatusException e = (ResponseStatusException) ex;
                    assertThat(e.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
                    assertThat(e.getReason()).isEqualTo("Cet email est déjà utilisé");
                });
    }
}