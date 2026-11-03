package com.smash.hit.dto;

import java.math.BigDecimal;

public record CourtDetailsResponse(

    Long courtId,
    String courtName,
    int courtNumber,
    BigDecimal hourlyPrice,
    boolean active

) {}