package com.smash.hit.dto;

import java.math.BigDecimal;

public record EquipmentDetailsResponse(

    Long equipmentId,
    String equipmentName,
    String brand,
    String description,
    BigDecimal rentalPrice,
    int totalQuantity,
    int availableQuantity,
    boolean active

) {}