package com.smash.hit.security;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

@Service
public class LoginRateLimitService {

    private static final int MAX_IP_REQUESTS = 30;

    private final Cache<String, AtomicInteger> ipAttempts =
            Caffeine.newBuilder()
                    .expireAfterWrite(Duration.ofMinutes(1))
                    .maximumSize(100_000)
                    .build();

    public boolean isIpBlocked(String ipAddress) {

        int count = ipAttempts
                .get(ipAddress, key -> new AtomicInteger(0))
                .incrementAndGet();

        return count > MAX_IP_REQUESTS;
    }
    
    
}