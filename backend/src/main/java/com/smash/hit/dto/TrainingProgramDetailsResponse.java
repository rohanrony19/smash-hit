package com.smash.hit.dto;

import java.math.BigDecimal;

import com.smash.hit.entity.TrainingType;

public record TrainingProgramDetailsResponse(

    Long trainingProgramId,
    String programName,
    String description,
    String skillLevel,
    TrainingType trainingType,
    BigDecimal price,
    int durationInWeeks,
    boolean active

) {}