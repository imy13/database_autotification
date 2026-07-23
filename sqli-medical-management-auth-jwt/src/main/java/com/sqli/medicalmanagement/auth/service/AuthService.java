package com.sqli.medicalmanagement.auth.service;

import com.sqli.medicalmanagement.auth.dto.LoginRequest;
import com.sqli.medicalmanagement.auth.dto.LoginResponse;
import com.sqli.medicalmanagement.auth.dto.RegisterRequest;
import com.sqli.medicalmanagement.auth.dto.UserResponse;
import com.sqli.medicalmanagement.domaine.entity.Admin;
import com.sqli.medicalmanagement.domaine.entity.Collaborateur;
import com.sqli.medicalmanagement.domaine.entity.Medecin;
import com.sqli.medicalmanagement.domaine.entity.Rh;
import com.sqli.medicalmanagement.domaine.entity.User;
import com.sqli.medicalmanagement.domaine.enums.Role;
import com.sqli.medicalmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect");
        }

        String token = jwtService.generateToken(user);

        return LoginResponse.builder()
                .access_token(token)
                .token_type("Bearer")
                .expires_in(JwtService.EXPIRATION_SECONDS)
                .user(toUserResponse(user))
                .build();
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cet email est déjà utilisé");
        }

        User user = createByRole(
                request.getRole(),
                request.getEmail(),
                request.getFirstName(),
                request.getLastName(),
                request.getPassword()
        );
        return toUserResponse(userRepository.save(user));
    }

    private User createByRole(Role role, String email, String prenom, String nom, String password) {
        return switch (role) {
            case ADMIN -> new Admin(email, prenom, nom, password);
            case RH -> new Rh(email, prenom, nom, password);
            case MEDECIN -> new Medecin(email, prenom, nom, password);
            case COLLABORATEUR -> new Collaborateur(email, prenom, nom, password);
        };
    }

    private UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .prenom(user.getPrenom())
                .nom(user.getNom())
                .role(user.getRole())
                .build();
    }
}
