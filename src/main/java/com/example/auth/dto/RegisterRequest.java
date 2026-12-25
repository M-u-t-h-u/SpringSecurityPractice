package com.example.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank String firstname,
    @NotBlank String lastname,
    @Email @NotBlank String email,
    @NotBlank @Size(min = 8, message = "Password must contain at least 8 characters") String password
) {}
