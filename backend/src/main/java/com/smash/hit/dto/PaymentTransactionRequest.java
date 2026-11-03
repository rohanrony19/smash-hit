package com.smash.hit.dto;

import java.util.List;

import com.smash.hit.entity.PaymentMethod;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record PaymentTransactionRequest(

    @NotNull(message = "Payment method is required")
    PaymentMethod paymentMethod,

    @NotEmpty(message = "At least one payment allocation is required")
    List<@Valid PaymentAllocationRequest> allocations

) {}