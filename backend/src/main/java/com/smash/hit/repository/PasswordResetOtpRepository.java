package com.smash.hit.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.PasswordResetOtp;

public interface PasswordResetOtpRepository
        extends JpaRepository<PasswordResetOtp, Long> {

    Optional<PasswordResetOtp> findByUserId(Long userId);
}