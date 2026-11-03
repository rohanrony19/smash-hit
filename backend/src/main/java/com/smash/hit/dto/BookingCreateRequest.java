package com.smash.hit.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.smash.hit.entity.BookingType;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public record BookingCreateRequest(

    @NotNull(message = "Court ID is required")
    Long courtId,

    @NotNull(message = "Booking date is required")
    @FutureOrPresent(message = "Booking date cannot be in the past")
    LocalDate bookingDate,

    @NotNull(message = "Start time is required")
    LocalTime startTime,

    @NotNull(message = "End time is required")
    LocalTime endTime,

    @NotNull(message = "Booking type is required")
    BookingType bookingType

) {}