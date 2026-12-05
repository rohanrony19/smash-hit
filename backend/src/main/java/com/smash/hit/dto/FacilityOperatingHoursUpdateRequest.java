package com.smash.hit.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

import jakarta.validation.constraints.NotNull;

public record FacilityOperatingHoursUpdateRequest(

    @NotNull(message = "Day of week is required")
    DayOfWeek dayOfWeek,

    LocalTime openingTime,

    LocalTime closingTime,

    boolean closed

) {}