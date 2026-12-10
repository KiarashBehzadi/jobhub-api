package com.kia.jobhubapi.user.dto;

import com.kia.jobhubapi.common.enums.Role;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        Role role
) {
}
