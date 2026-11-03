package com.smash.hit.dto;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record RentalCreateRequest(

    @NotNull(message = "Expected return date is required")
    @Future(message = "Expected return date must be in the future")
    LocalDateTime expectedReturnDate,

    @NotEmpty(message = "At least one rental item is required")
    List<@Valid RentalItemRequest> items

) {}