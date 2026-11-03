package com.smash.hit.dto;

import jakarta.validation.constraints.NotNull;

public record TrainingProgramEnrollmentRequest(

    @NotNull(message = "Training schedule ID is required")
    Long trainingScheduleId

) {}