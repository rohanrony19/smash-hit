package com.smash.hit.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.Booking;
import com.smash.hit.entity.BookingStatus;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUser_Id(Long userId);

    List<Booking> findByCourt_IdAndBookingDate(Long courtId, LocalDate bookingDate);

    List<Booking> findByCourt_IdAndBookingDateAndStatusIn(
            Long courtId,
            LocalDate bookingDate,
            List<BookingStatus> statuses
    );

    List<Booking> findByStatusAndHoldExpiresAtBefore(
            BookingStatus status,
            LocalDateTime currentTime
    );
}