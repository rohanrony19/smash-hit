package com.smash.hit.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record FacilityOperatingHoursResponse(

    Long operatingHoursId,
    DayOfWeek dayOfWeek,
    LocalTime openingTime,
    LocalTime closingTime,
    boolean closed

) {}