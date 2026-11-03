package com.smash.hit.dto;

public record PaymentAllocationRequest(

    Long bookingId,
    Long collaborativeParticipantId,
    Long membershipId,
    Long trainingEnrollmentId,
    Long rentalId,
    Long orderId

) {}