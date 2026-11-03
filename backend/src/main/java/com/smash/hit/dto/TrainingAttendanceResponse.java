package com.smash.hit.dto;

import java.time.LocalDate;

import com.smash.hit.entity.AttendanceStatus;

public record TrainingAttendanceResponse(

    Long attendanceId,
    Long trainingEnrollmentId,
    String studentName,
    LocalDate attendanceDate,
    AttendanceStatus status

) {}