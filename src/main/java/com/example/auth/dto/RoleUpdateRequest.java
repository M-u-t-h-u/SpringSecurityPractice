package com.example.auth.dto;

import jakarta.validation.constraints.NotNull;
import com.example.auth.entity.Role;

public record RoleUpdateRequest(
        @NotNull(message = "Role is required")
        Role role
) {}
