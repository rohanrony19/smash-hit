package com.smash.hit.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.smash.hit.entity.RentalStatus;

public record RentalDetailsResponse(

    Long rentalId,
    LocalDateTime rentalDate,
    LocalDateTime expectedReturnDate,
    LocalDateTime actualReturnDate,
    BigDecimal totalAmount,
    RentalStatus status,
    List<RentalItemResponse> items

) {}