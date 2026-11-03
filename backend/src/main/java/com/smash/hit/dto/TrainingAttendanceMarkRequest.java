package com.smash.hit.dto;

import java.time.LocalDate;

import com.smash.hit.entity.AttendanceStatus;

import jakarta.validation.constraints.NotNull;

public record TrainingAttendanceMarkRequest(

    @NotNull(message = "Training enrollment ID is required")
    Long trainingEnrollmentId,

    @NotNull(message = "Attendance date is required")
    LocalDate attendanceDate,

    @NotNull(message = "Attendance status is required")
    AttendanceStatus status

) {}