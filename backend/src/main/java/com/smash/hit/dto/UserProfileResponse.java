package com.smash.hit.dto;

public record UserProfileResponse(
    Long id,
    String fullName,
    String email,
    String phoneNumber,
    String role
) {}