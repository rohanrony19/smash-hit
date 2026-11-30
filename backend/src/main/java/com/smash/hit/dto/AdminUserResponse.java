package com.smash.hit.dto;

import java.time.LocalDateTime;

public record AdminUserResponse(

    Long id,
    String fullName,
    String email,
    String phoneNumber,
    String role,
    boolean active,
    int loginAttempts,
    boolean locked,
    LocalDateTime lockUntil

) {}