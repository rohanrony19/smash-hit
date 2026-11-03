package com.smash.hit.repository;

import java.time.DayOfWeek;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.TrainingSchedule;

public interface TrainingScheduleRepository extends JpaRepository<TrainingSchedule, Long> {

    List<TrainingSchedule> findByActiveTrue();

    List<TrainingSchedule> findByCoach_IdAndActiveTrue(Long coachId);

    List<TrainingSchedule> findByTrainingProgram_IdAndActiveTrue(Long trainingProgramId);

    List<TrainingSchedule> findByDayOfWeekAndActiveTrue(DayOfWeek dayOfWeek);

    List<TrainingSchedule> findByCoach_IdAndDayOfWeekAndActiveTrue(
            Long coachId,
            DayOfWeek dayOfWeek
    );
}