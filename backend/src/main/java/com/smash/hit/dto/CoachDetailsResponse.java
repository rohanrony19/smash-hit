package com.smash.hit.dto;

public record CoachDetailsResponse(

    Long coachId,
    String coachName,
    String phoneNumber,
    String email,
    int experienceYears,
    String specialization,
    boolean active

) {}