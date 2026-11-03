package com.smash.hit.dto;

import jakarta.validation.constraints.NotNull;

public record CollaborativeBookingJoinRequest(

    @NotNull(message = "Booking ID is required")
    Long bookingId

) {}