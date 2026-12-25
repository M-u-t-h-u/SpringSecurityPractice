package com.example.auth.controller;

import com.example.auth.dto.SuccessResponseProjection;
import com.example.auth.dto.UserResponse;
import com.example.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final AuthService authService;

    public UserController(AuthService authService) { this.authService = authService; }

    @GetMapping("/me")
    public ResponseEntity<SuccessResponseProjection<UserResponse>> myProfile(Authentication authentication) {

        SuccessResponseProjection<UserResponse> response = authService.getProfile(authentication.getName());

        return ResponseEntity.ok(response);
    }
}
