package com.smash.hit.dto;

import java.math.BigDecimal;
import java.time.LocalTime;

public record BookingAvailabilityResponse(

    Long courtId,
    String courtName,
    int courtNumber,
    BigDecimal hourlyPrice,
    LocalTime startTime,
    LocalTime endTime

) {}