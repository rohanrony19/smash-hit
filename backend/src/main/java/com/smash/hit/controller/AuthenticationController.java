package com.smash.hit.controller;

import com.smash.hit.dto.AuthenticationResponse;
import com.smash.hit.dto.ForgotPasswordRequest;
import com.smash.hit.dto.ResetPasswordRequest;
import com.smash.hit.dto.UserLoginRequest;
import com.smash.hit.dto.UserProfileResponse;
import com.smash.hit.dto.UserRegistrationRequest;
import com.smash.hit.security.LoginRateLimitService;
import com.smash.hit.security.PasswordResetRateLimitService;
import com.smash.hit.service.AuthenticationService;
import com.smash.hit.service.PasswordResetService;
import com.smash.hit.service.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import java.util.Map;

import org.springframework.core.task.TaskRejectedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final UserService userService;
    private final LoginRateLimitService loginRateLimitService;
    private final PasswordResetService passwordResetService;
    private final PasswordResetRateLimitService passwordResetRateLimitService;

    public AuthenticationController(
            AuthenticationService authenticationService,
            UserService userService,
            LoginRateLimitService loginRateLimitService,
            PasswordResetService passwordResetService,
            PasswordResetRateLimitService passwordResetRateLimitService) {

        this.authenticationService = authenticationService;
        this.userService = userService;
        this.loginRateLimitService = loginRateLimitService;
        this.passwordResetService = passwordResetService;
        this.passwordResetRateLimitService = passwordResetRateLimitService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserProfileResponse> register(
            @Valid @RequestBody UserRegistrationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.registerUser(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(
            @Valid @RequestBody UserLoginRequest request,
            HttpServletRequest httpRequest) {

        String ipAddress = httpRequest.getRemoteAddr();

        if (loginRateLimitService.isIpBlocked(ipAddress)) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .build();
        }

        return ResponseEntity.ok(authenticationService.login(request));
    }
    
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequest request,
            HttpServletRequest httpRequest) {

        if (passwordResetRateLimitService.isForgotPasswordBlocked(
                httpRequest.getRemoteAddr())) {

            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Too many requests. Try again later.");
        }

        try {
            passwordResetService.forgotPassword(request.email());
        } catch (TaskRejectedException ex) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Please try again later.");
        }

        return ResponseEntity.ok(
                "If the account exists, an OTP will be sent.");
    }
    
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request,
            HttpServletRequest httpRequest) {

        if (passwordResetRateLimitService.isResetPasswordBlocked(
                httpRequest.getRemoteAddr())) {

            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Too many requests. Try again later.");
        }

        if (!passwordResetService.resetPassword(request)) {
            return ResponseEntity.badRequest()
                    .body("Invalid or expired OTP");
        }

        return ResponseEntity.ok("Password reset successful");
    }
    
    @PostMapping("/logout")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<Map<String, String>> logout(
            Authentication authentication) {

        authenticationService.logout(authentication.getName());

        return ResponseEntity.ok(
                Map.of("message", "Logged out successfully")
        );
    }
}