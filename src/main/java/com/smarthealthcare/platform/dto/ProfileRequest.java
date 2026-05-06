package com.smarthealthcare.platform.dto;

import com.smarthealthcare.platform.entity.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record ProfileRequest(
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
