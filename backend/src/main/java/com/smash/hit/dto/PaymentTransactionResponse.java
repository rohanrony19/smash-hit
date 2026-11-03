package com.smash.hit.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.smash.hit.entity.PaymentMethod;
import com.smash.hit.entity.PaymentStatus;

public record PaymentTransactionResponse(

    Long paymentTransactionId,
    BigDecimal totalAmount,
    PaymentMethod paymentMethod,
    PaymentStatus paymentStatus,
    String transactionId,
    LocalDateTime paymentDate

) {}