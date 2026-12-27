
package com.example.auth.service;

import com.example.auth.dto.RoleUpdateRequest;
import com.example.auth.dto.SuccessResponseProjection;
import com.example.auth.entity.Role;
import com.example.auth.entity.User;
import com.example.auth.classexception.IncidentException;
import com.example.auth.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final UserRepository userRepository;

    public AdminService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public SuccessResponseProjection<Void> updateUserRole(
            Long userId,
            RoleUpdateRequest request,
            String currentAdminEmail) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IncidentException(
                        "User not found",
                        HttpStatus.NOT_FOUND
                ));

        if (user.getEmail().equals(currentAdminEmail)
                && request.role() == Role.USER) {

            throw new IncidentException(
                    "You cannot demote yourself",
                    HttpStatus.FORBIDDEN
            );
        }

        user.setRole(request.role());

        userRepository.save(user);

        return new SuccessResponseProjection<>(
                true,
                "User role updated successfully",
                null
        );
    }
}
