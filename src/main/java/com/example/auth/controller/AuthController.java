package com.example.auth.controller;

import com.example.auth.dto.*;
import com.example.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.status;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<SuccessResponseProjection<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {

        SuccessResponseProjection<UserResponse> response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<SuccessResponseProjection<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {

        SuccessResponseProjection<AuthResponse> response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
