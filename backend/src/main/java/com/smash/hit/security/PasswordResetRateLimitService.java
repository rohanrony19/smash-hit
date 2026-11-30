package com.smash.hit.security;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

@Service
public class PasswordResetRateLimitService {

    private final Cache<String, AtomicInteger> forgotAttempts =
            Caffeine.newBuilder()
                    .expireAfterWrite(Duration.ofMinutes(15))
                    .maximumSize(100_000)
                    .build();

    private final Cache<String, AtomicInteger> resetAttempts =
            Caffeine.newBuilder()
                    .expireAfterWrite(Duration.ofMinutes(15))
                    .maximumSize(100_000)
                    .build();

    public boolean isForgotPasswordBlocked(String ipAddress) {

        return forgotAttempts.get(ipAddress,
                key -> new AtomicInteger(0))
                .incrementAndGet() > 5;
    }

    public boolean isResetPasswordBlocked(String ipAddress) {

        return resetAttempts.get(ipAddress,
                key -> new AtomicInteger(0))
                .incrementAndGet() > 10;
    }
}