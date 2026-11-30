package com.smash.hit.service;

import java.nio.charset.StandardCharsets; 
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Locale;

import org.springframework.mail.MailException;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smash.hit.dto.ResetPasswordRequest;
import com.smash.hit.entity.PasswordResetOtp;
import com.smash.hit.entity.User;
import com.smash.hit.repository.PasswordResetOtpRepository;
import com.smash.hit.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordResetOtpRepository otpRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    private final SecureRandom secureRandom = new SecureRandom();

    public PasswordResetService(
            UserRepository userRepository,
            PasswordResetOtpRepository otpRepository,
            PasswordEncoder passwordEncoder,
            EmailService emailService) {

        this.userRepository = userRepository;
        this.otpRepository = otpRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @Async("passwordResetExecutor")
    @Transactional
    public void forgotPassword(String email) {

        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

        userRepository.findByEmailForUpdate(normalizedEmail)
                .filter(user -> user.isActive())
                .ifPresent(user -> {

                    LocalDateTime now = LocalDateTime.now();

                    PasswordResetOtp resetOtp = otpRepository
                            .findByUserId(user.getId())
                            .orElseGet(PasswordResetOtp::new);

                    if (resetOtp.getCreatedAt() != null &&
                        resetOtp.getCreatedAt().plusMinutes(1).isAfter(now)) {
                        return;
                    }

                    String otp = String.format(Locale.ROOT, "%06d",
                            secureRandom.nextInt(1_000_000));

                    resetOtp.setUser(user);
                    resetOtp.setOtpHash(passwordEncoder.encode(otp));
                    resetOtp.setCreatedAt(now);
                    resetOtp.setExpiresAt(now.plusMinutes(5));
                    resetOtp.setAttempts(0);
                    resetOtp.setUsed(false);

                    otpRepository.save(resetOtp);

                    try {
                        emailService.sendEmail(
                                user.getEmail(),
                                "Smash-Hit Password Reset",
                                "Your OTP is: " + otp +
                                "\nThis OTP expires in 5 minutes."
                        );
                    } catch (MailException ex) {
                        resetOtp.setUsed(true);
                        log.error("Password reset email delivery failed");
                    }
                });
    }
    
    @Transactional
    public boolean resetPassword(ResetPasswordRequest request) {

        String email = request.email().trim().toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmailForUpdate(email)
                .orElse(null);

        if (user == null || !user.isActive()) {
            return false;
        }

        PasswordResetOtp resetOtp = otpRepository
                .findByUserId(user.getId())
                .orElse(null);

        if (resetOtp == null ||
            resetOtp.isUsed() ||
            !resetOtp.getExpiresAt().isAfter(LocalDateTime.now()) ||
            resetOtp.getAttempts() >= 5) {

            return false;
        }

        if (!passwordEncoder.matches(request.otp(), resetOtp.getOtpHash())) {

            resetOtp.setAttempts(resetOtp.getAttempts() + 1);
            return false;
        }

        String newPassword = request.newPassword();

        if (newPassword.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Password exceeds 72 bytes");
        }

        if (passwordEncoder.matches(newPassword, user.getPassword())) {
            throw new IllegalArgumentException(
                    "New password must be different from current password");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        user.setTokenVersion(user.getTokenVersion() + 1);
        user.setLoginAttempts(0);
        user.setLockUntil(null);

        resetOtp.setUsed(true);

        return true;
    }
}