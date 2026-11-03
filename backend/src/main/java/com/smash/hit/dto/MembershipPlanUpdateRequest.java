package com.smash.hit.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MembershipPlanUpdateRequest(

    @NotBlank(message = "Plan name is required")
    String planName,

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least one day")
    Integer durationInDays,

    @NotNull(message = "Plan price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    BigDecimal price,

    @NotNull(message = "Discount percentage is required")
    @DecimalMin(value = "0.0", message = "Discount cannot be negative")
    BigDecimal discountPercentage,

    @NotNull(message = "Active status is required")
    Boolean active

) {}