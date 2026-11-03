package com.smash.hit.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EquipmentUpdateRequest(

    @NotBlank(message = "Equipment name is required")
    String equipmentName,

    String brand,

    String description,

    @NotNull(message = "Rental price is required")
    @DecimalMin(value = "0.01", message = "Rental price must be greater than zero")
    BigDecimal rentalPrice,

    @NotNull(message = "Total quantity is required")
    @Min(value = 1, message = "Total quantity must be at least 1")
    Integer totalQuantity,

    @NotNull(message = "Active status is required")
    Boolean active

) {}