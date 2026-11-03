package com.smash.hit.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record RentalItemRequest(

    @NotNull(message = "Equipment ID is required")
    Long equipmentId,

    @Min(value = 1, message = "Quantity must be at least 1")
    int quantity

) {}