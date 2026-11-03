package com.smash.hit.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record TrainingScheduleUpdateRequest(

    @NotNull(message = "Coach ID is required")
    Long coachId,

    @NotNull(message = "Training program ID is required")
    Long trainingProgramId,

    @NotNull(message = "Day of week is required")
    DayOfWeek dayOfWeek,

    @NotNull(message = "Start time is required")
    LocalTime startTime,

    @NotNull(message = "End time is required")
    LocalTime endTime,

    @NotNull(message = "Maximum students is required")
    @Min(value = 1, message = "Maximum students must be at least 1")
    Integer maxStudents,

    @NotNull(message = "Active status is required")
    Boolean active

) {}