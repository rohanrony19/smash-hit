package com.smash.hit.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.DayOfWeek;

import com.smash.hit.entity.EnrollmentStatus;

public record TrainingProgramEnrollmentResponse(

    Long enrollmentId,
    Long trainingScheduleId,
    String programName,
    String coachName,
    DayOfWeek dayOfWeek,
    LocalTime startTime,
    LocalTime endTime,
    LocalDate enrollmentDate,
    EnrollmentStatus status

) {}