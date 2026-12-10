package com.kia.jobhubapi.user.dto;

import com.kia.jobhubapi.common.enums.Role;

public record UserRequest(
        String fullName,
        String email,
        String password,
        Role role
) {
}
