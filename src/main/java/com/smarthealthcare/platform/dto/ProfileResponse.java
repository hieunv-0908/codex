package com.smarthealthcare.platform.dto;

import com.smarthealthcare.platform.entity.Gender;
import com.smarthealthcare.platform.entity.Role;
import java.time.LocalDate;

public record ProfileResponse(
        Long userId,
        String username,
        Role role,
        String fullName,
        String email,
        String phone,
        String address,
        LocalDate dateOfBirth,
        Gender gender,
        Long specialtyId,
        String specialtyName,
        String professionalTitle
) {
}
