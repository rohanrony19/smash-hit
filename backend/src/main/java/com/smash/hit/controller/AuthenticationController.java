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

import com.smash.hit.dto.MessageResponse;
import org.springframework.web.server.ResponseStatusException;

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

        if (loginRateLimitService.isIpBlocked(httpRequest.getRemoteAddr())) {
            throw new ResponseStatusException(
                    HttpStatus.TOO_MANY_REQUESTS,
                    "Too many login attempts. Try again later.");
        }

        return ResponseEntity.ok(authenticationService.login(request));
    }
    
    @PostMapping("/forgot-password")
    public ResponseEntity<MessageResponse> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequest request,
            HttpServletRequest httpRequest) {

        if (passwordResetRateLimitService.isForgotPasswordBlocked(
                httpRequest.getRemoteAddr())) {

            throw new ResponseStatusException(
                    HttpStatus.TOO_MANY_REQUESTS,
                    "Too many requests. Try again later.");
        }

        try {
            passwordResetService.forgotPassword(request.email());
        } catch (TaskRejectedException ex) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Please try again later.");
        }

        return ResponseEntity.ok(new MessageResponse(
                "If the account exists, an OTP will be sent."));
    }
    
    @PostMapping("/reset-password")
    public ResponseEntity<MessageResponse> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request,
            HttpServletRequest httpRequest) {

        if (passwordResetRateLimitService.isResetPasswordBlocked(
                httpRequest.getRemoteAddr())) {

            throw new ResponseStatusException(
                    HttpStatus.TOO_MANY_REQUESTS,
                    "Too many requests. Try again later.");
        }

        if (!passwordResetService.resetPassword(request)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid or expired OTP");
        }

        return ResponseEntity.ok(
                new MessageResponse("Password reset successful"));
    }
    
    @PostMapping("/logout")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<MessageResponse> logout(
            Authentication authentication) {

        authenticationService.logout(authentication.getName());

        return ResponseEntity.ok(
                new MessageResponse("Logged out successfully"));
    }
}