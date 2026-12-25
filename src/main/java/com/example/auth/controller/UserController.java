package com.example.auth.controller;

import com.example.auth.dto.UserResponse;
import com.example.auth.service.AuthService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final AuthService authService;

    public UserController(AuthService authService) { this.authService = authService; }

    @GetMapping("/me")
    public UserResponse myProfile(Authentication authentication) {
        return authService.getProfile(authentication.getName());
    }
}
