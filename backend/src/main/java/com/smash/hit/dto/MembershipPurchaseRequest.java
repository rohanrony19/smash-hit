package com.smash.hit.dto;

import jakarta.validation.constraints.NotNull;

public record MembershipPurchaseRequest(

    @NotNull(message = "Membership plan ID is required")
    Long membershipPlanId

) {}