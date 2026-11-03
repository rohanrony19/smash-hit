package com.smash.hit.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import com.smash.hit.entity.BookingStatus;
import com.smash.hit.entity.BookingType;

public record BookingDetailsResponse(

    Long bookingId,
    Long courtId,
    String courtName,
    int courtNumber,
    LocalDate bookingDate,
    LocalTime startTime,
    LocalTime endTime,
    BookingType bookingType,
    BookingStatus status,
    BigDecimal totalAmount

) {}