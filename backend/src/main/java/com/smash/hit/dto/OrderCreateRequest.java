package com.smash.hit.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public record OrderCreateRequest(

    @NotEmpty(message = "At least one product is required")
    List<@Valid OrderItemRequest> items

) {}