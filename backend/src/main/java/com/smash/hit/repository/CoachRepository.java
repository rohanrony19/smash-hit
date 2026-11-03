package com.smash.hit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.Coach;

public interface CoachRepository extends JpaRepository<Coach, Long> {

    List<Coach> findByActiveTrue();

    Optional<Coach> findByEmail(String email);

    boolean existsByEmail(String email);
}