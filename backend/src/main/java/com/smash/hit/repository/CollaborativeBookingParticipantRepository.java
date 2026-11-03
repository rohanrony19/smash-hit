package com.smash.hit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.CollaborativeBookingParticipant;
import com.smash.hit.entity.ParticipantStatus;

public interface CollaborativeBookingParticipantRepository
        extends JpaRepository<CollaborativeBookingParticipant, Long> {

    List<CollaborativeBookingParticipant> findByBooking_Id(Long bookingId);

    boolean existsByBooking_IdAndUser_IdAndStatus(
            Long bookingId,
            Long userId,
            ParticipantStatus status
    );

    long countByBooking_IdAndStatus(
            Long bookingId,
            ParticipantStatus status
    );

    List<CollaborativeBookingParticipant> findByUser_IdAndStatus(
            Long userId,
            ParticipantStatus status
    );
}