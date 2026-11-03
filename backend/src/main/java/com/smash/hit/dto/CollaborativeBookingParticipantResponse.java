package com.smash.hit.dto;

import java.math.BigDecimal;

import com.smash.hit.entity.ParticipantStatus;

public record CollaborativeBookingParticipantResponse(

    Long participantId,
    Long userId,
    String fullName,
    ParticipantStatus status,
    BigDecimal contributionAmount

) {}