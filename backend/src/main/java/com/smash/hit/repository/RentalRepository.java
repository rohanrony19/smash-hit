package com.smash.hit.repository;

import java.util.List; 

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.Rental;
import com.smash.hit.entity.RentalStatus;
import java.time.LocalDateTime;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByUser_Id(Long userId);

    List<Rental> findByStatus(RentalStatus status);

    List<Rental> findByUser_IdAndStatus(Long userId, RentalStatus status);

    List<Rental> findByStatusAndExpectedReturnDateBefore(
            RentalStatus status,
            LocalDateTime currentDateTime
    );
}