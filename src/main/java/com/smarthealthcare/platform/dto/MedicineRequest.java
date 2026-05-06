package com.smarthealthcare.platform.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record MedicineRequest(
        @NotBlank @Size(max = 120) String name,
        @NotBlank @Size(max = 60) String unit,
        @NotNull @Min(0) Integer stockQuantity,
        @NotNull @DecimalMin("0.00") BigDecimal price,
        @Size(max = 500) String description
) {
}
