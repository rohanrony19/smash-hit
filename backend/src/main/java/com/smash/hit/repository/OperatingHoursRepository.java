package com.smash.hit.repository;

import java.time.DayOfWeek;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.OperatingHours;

public interface OperatingHoursRepository extends JpaRepository<OperatingHours, Long> {

    Optional<OperatingHours> findByDayOfWeek(DayOfWeek dayOfWeek);
}