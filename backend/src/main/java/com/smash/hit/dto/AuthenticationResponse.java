package com.smash.hit.dto;

public record AuthenticationResponse(
        String accessToken,
        String tokenType,
        long expiresIn,
        UserProfileResponse user
) {}