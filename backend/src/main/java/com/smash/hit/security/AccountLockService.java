package com.smash.hit.security;

import java.time.LocalDateTime;
import java.util.Locale;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smash.hit.entity.User;
import com.smash.hit.exception.ResourceNotFoundException;
import com.smash.hit.repository.UserRepository;

@Service
public class AccountLockService {

    private final UserRepository userRepository;

    public AccountLockService(
            UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public boolean isLocked(String email) {

        return userRepository.findByEmail(email)
                .map(user -> user.getLockUntil() != null
                        && user.getLockUntil().isAfter(LocalDateTime.now()))
                .orElse(false);
    }
    
    @Transactional
    public void loginFailed(String email) {

        userRepository.findByEmailForUpdate(email).ifPresent(user -> {

            LocalDateTime now = LocalDateTime.now();

            if (user.getLockUntil() != null) {

                if (user.getLockUntil().isAfter(now)) {
                    return;
                }

                user.setLoginAttempts(0);
                user.setLockUntil(null);
            }

            user.setLoginAttempts(user.getLoginAttempts() + 1);

            if (user.getLoginAttempts() >= 5) {
                user.setLockUntil(now.plusMinutes(15));
            }
        });
    }
    
    @Transactional
    public void loginSucceeded(String email) {

        userRepository.findByEmailForUpdate(email).ifPresent(user -> {

            LocalDateTime now = LocalDateTime.now();

            if (user.getLockUntil() != null
                    && user.getLockUntil().isAfter(now)) {
                throw new BadCredentialsException("Invalid credentials");
            }

            user.setLoginAttempts(0);
            user.setLockUntil(null);
        });
    }
    
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void unlockAccount(String email) {

        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmailForUpdate(normalizedEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        user.setLoginAttempts(0);
        user.setLockUntil(null);

    }
}