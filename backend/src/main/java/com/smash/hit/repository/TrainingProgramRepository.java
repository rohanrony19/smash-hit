package com.smash.hit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.TrainingProgram;

public interface TrainingProgramRepository extends JpaRepository<TrainingProgram, Long> {

    List<TrainingProgram> findByActiveTrue();

    Optional<TrainingProgram> findByProgramName(String programName);

    boolean existsByProgramName(String programName);
}