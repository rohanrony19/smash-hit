package com.smash.hit.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.smash.hit.entity.OrderStatus;

public record OrderDetailsResponse(

    Long orderId,
    LocalDateTime orderDate,
    BigDecimal totalAmount,
    OrderStatus status,
    List<OrderItemResponse> items

) {}