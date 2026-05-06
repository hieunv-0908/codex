package com.smarthealthcare.platform.dto;

import com.smarthealthcare.platform.entity.Role;

public record LoginResponse(Long userId, String username, Role role, String fullName) {
}
