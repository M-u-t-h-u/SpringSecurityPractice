package com.example.auth.controller;

import com.example.auth.dto.RoleUpdateRequest;
import com.example.auth.dto.SuccessResponseProjection;
import com.example.auth.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

        private final AdminService adminService;

        public AdminController(AdminService adminService) {
             this.adminService = adminService;
        }

        @GetMapping("/dashboard")
        public String adminDashboard() {
            return "Welcome to the Admin Dashboard!";
        }

    @PutMapping("/users/{id}/role")
    public ResponseEntity<SuccessResponseProjection<Void>> updateUserRole(
            @PathVariable Long id,
            @Valid @RequestBody RoleUpdateRequest request,
            Authentication authentication) {

        SuccessResponseProjection<Void> response =
                adminService.updateUserRole(id, request, authentication.getName());

        return ResponseEntity.ok(response);
    }
}
