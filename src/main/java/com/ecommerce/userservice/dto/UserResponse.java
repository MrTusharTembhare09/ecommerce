package com.ecommerce.userservice.dto;

import com.ecommerce.userservice.entity.Role;
import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String email,
        Role role,
        LocalDateTime createdAt
) {}