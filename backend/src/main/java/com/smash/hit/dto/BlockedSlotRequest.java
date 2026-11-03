package com.smash.hit.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BlockedSlotRequest(

    @NotNull(message = "Court ID is required")
    Long courtId,

    @NotNull(message = "Block date is required")
    @FutureOrPresent(message = "Block date cannot be in the past")
    LocalDate blockDate,

    @NotNull(message = "Start time is required")
    LocalTime startTime,

    @NotNull(message = "End time is required")
    LocalTime endTime,

    @NotBlank(message = "Reason is required")
    String reason

) {}