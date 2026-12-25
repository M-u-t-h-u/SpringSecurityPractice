package com.example.auth.service;

import com.example.auth.classexception.IncidentException;
import com.example.auth.dto.*;
import com.example.auth.entity.User;
import com.example.auth.repository.UserRepository;
import com.example.auth.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public SuccessResponseProjection<UserResponse> register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IncidentException(
                    "Email is already registered",
                    HttpStatus.CONFLICT
            );
        }
        User user = new User(request.firstname(), request.lastname(), request.email(),
                             passwordEncoder.encode(request.password()));

        User saved = userRepository.save(user);

        UserResponse response = toUserResponse(saved);

        return new SuccessResponseProjection<>(
                true,
                "User registered successfully",
                response
        );
    }

    public SuccessResponseProjection<AuthResponse> login(LoginRequest request) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.email(),
                            request.password()
                    )
            );
        } catch (BadCredentialsException ex) {
            throw new IncidentException(
                    "Invalid email or password",
                    HttpStatus.UNAUTHORIZED
            );
        }

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new IncidentException(
                        "Invalid email or password",
                        HttpStatus.UNAUTHORIZED
                ));

        AuthResponse authResponse = new AuthResponse(
                jwtService.generateToken(user),
                "Bearer"
        );

        return new SuccessResponseProjection<>(
                true,
                "Login successful",
                authResponse
        );
    }

    public SuccessResponseProjection<UserResponse> getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IncidentException(
                        "User not found",
                        HttpStatus.NOT_FOUND
                ));

        UserResponse response = toUserResponse(user);

        return new SuccessResponseProjection<>(
                true,
                "Profile retrieved successfully",
                response
        );
    }

    private UserResponse toUserResponse(User user) {
        return new UserResponse(user.getId(), user.getFirstname(), user.getLastname(), user.getEmail());
    }
}
