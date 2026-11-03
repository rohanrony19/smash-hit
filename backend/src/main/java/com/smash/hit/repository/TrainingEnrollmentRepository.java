package com.smash.hit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.TrainingEnrollment;
import com.smash.hit.entity.EnrollmentStatus;

public interface TrainingEnrollmentRepository extends JpaRepository<TrainingEnrollment, Long> {

    List<TrainingEnrollment> findByUser_Id(Long userId);

    List<TrainingEnrollment> findByTrainingSchedule_Id(Long trainingScheduleId);

    List<TrainingEnrollment> findByUser_IdAndStatus(
            Long userId,
            EnrollmentStatus status
    );

    long countByTrainingSchedule_IdAndStatus(
            Long trainingScheduleId,
            EnrollmentStatus status
    );
}