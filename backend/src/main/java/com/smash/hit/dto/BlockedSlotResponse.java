package com.smash.hit.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record BlockedSlotResponse(

    Long blockedSlotId,
    Long courtId,
    String courtName,
    int courtNumber,
    LocalDate blockDate,
    LocalTime startTime,
    LocalTime endTime,
    String reason
  
) {}