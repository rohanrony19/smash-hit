package com.smash.hit.dto;

import java.math.BigDecimal;

public record ProductDetailsResponse(

    Long productId,
    String productName,
    String brand,
    String description,
    BigDecimal price,
    int stockQuantity,
    boolean active

) {}