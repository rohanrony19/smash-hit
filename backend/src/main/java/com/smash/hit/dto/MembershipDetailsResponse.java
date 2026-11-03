package com.smash.hit.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MembershipDetailsResponse(

    Long membershipId,
    Long membershipPlanId,
    String planName,
    LocalDate startDate,
    LocalDate endDate,
    BigDecimal price,
    boolean active

) {}