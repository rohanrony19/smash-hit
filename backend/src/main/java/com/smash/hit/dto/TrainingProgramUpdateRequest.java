package com.smash.hit.dto;

import java.math.BigDecimal;

import com.smash.hit.entity.TrainingType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TrainingProgramUpdateRequest(

    @NotBlank(message = "Program name is required")
    String programName,

    String description,

    @NotBlank(message = "Skill level is required")
    String skillLevel,

    @NotNull(message = "Training type is required")
    TrainingType trainingType,

    @NotNull(message = "Program price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    BigDecimal price,

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least one week")
    Integer durationInWeeks,

    @NotNull(message = "Active status is required")
    Boolean active

) {}