package com.smarthealthcare.platform.dto;

import com.smarthealthcare.platform.entity.Gender;
import com.smarthealthcare.platform.entity.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record RegisterRequest(
        @NotBlank @Size(min = 4, max = 80) String username,
        @NotBlank @Size(min = 8, max = 120) String password,
        @NotNull Role role,
        @NotBlank @Size(max = 120) String fullName,
        @Size(max = 150) String email,
        @Size(max = 30) String phone,
        @Size(max = 255) String address,
        LocalDate dateOfBirth,
        Gender gender,
        Long specialtyId,
        @Size(max = 255) String professionalTitle
) {
}
