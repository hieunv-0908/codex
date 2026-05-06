package com.smarthealthcare.platform.dto;

import java.math.BigDecimal;

public record MedicineResponse(Long id, String name, String unit, Integer stockQuantity, BigDecimal price, String description) {
}
