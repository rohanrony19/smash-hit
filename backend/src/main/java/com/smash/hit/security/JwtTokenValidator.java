package com.smash.hit.security;

import com.smash.hit.repository.UserRepository;

import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenValidator implements OAuth2TokenValidator<Jwt> {

    private final UserRepository userRepository;

    public JwtTokenValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OAuth2TokenValidatorResult validate(Jwt jwt) {

        String email = jwt.getSubject();
        Object version = jwt.getClaims().get("tokenVersion");
        String role = jwt.getClaimAsString("role");

        if (email == null || !(version instanceof Number tokenVersion)) {
            return invalidToken();
        }

        return userRepository.findByEmail(email)
                .filter(user -> user.isActive())
                .filter(user -> user.getTokenVersion()
                        == tokenVersion.longValue())
                .filter(user -> user.getRole().name().equals(role))
                .map(user -> OAuth2TokenValidatorResult.success())
                .orElseGet(this::invalidToken);
    }

    private OAuth2TokenValidatorResult invalidToken() {

        return OAuth2TokenValidatorResult.failure(
                new OAuth2Error("invalid_token",
                        "Token is no longer valid", null));
    }
}