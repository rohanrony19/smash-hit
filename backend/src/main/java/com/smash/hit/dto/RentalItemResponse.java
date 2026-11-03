package com.smash.hit.dto;

import java.math.BigDecimal;

public record RentalItemResponse(

    Long rentalItemId,
    Long equipmentId,
    String equipmentName,
    int quantity,
    BigDecimal rentalPrice

) {}