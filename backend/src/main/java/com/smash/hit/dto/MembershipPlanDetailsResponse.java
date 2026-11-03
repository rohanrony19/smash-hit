package com.smash.hit.dto;

import java.math.BigDecimal;

public record MembershipPlanDetailsResponse(

    Long membershipPlanId,
    String planName,
    int durationInDays,
    BigDecimal price,
    BigDecimal discountPercentage,
    boolean active

) {}