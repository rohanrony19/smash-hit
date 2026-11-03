package com.smash.hit.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CourtUpdateRequest(

    @NotNull(message = "Court number is required")
    @Min(value = 1, message = "Court number must be at least 1")
    Integer courtNumber,

    @NotNull(message = "Hourly price is required")
    @DecimalMin(value = "0.01", message = "Hourly price must be greater than zero")
    BigDecimal hourlyPrice,

    @NotNull(message = "Active status is required")
    Boolean active

) {}