package com.smash.hit.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.TrainingAttendance;

public interface TrainingAttendanceRepository extends JpaRepository<TrainingAttendance, Long> {

    List<TrainingAttendance> findByTrainingEnrollment_Id(Long trainingEnrollmentId);

    Optional<TrainingAttendance> findByTrainingEnrollment_IdAndAttendanceDate(
            Long trainingEnrollmentId,
            LocalDate attendanceDate
    );

    List<TrainingAttendance> findByTrainingEnrollment_User_Id(Long userId);

    List<TrainingAttendance> findByAttendanceDate(LocalDate attendanceDate);
}