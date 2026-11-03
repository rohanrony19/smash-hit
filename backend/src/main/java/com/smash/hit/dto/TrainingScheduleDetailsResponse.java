package com.smash.hit.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record TrainingScheduleDetailsResponse(

    Long trainingScheduleId,
    Long coachId,
    String coachName,
    Long trainingProgramId,
    String programName,
    DayOfWeek dayOfWeek,
    LocalTime startTime,
    LocalTime endTime,
    int maxStudents,
    boolean active

) {}