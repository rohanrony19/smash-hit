package com.smash.hit.dto;

import jakarta.validation.constraints.*;

public record ResetPasswordRequest(

    @NotBlank
    @Email
    String email,

    @NotBlank
    @Pattern(regexp = "\\d{6}")
    String otp,

    @NotBlank
    @Size(min = 12, max = 72, message = "Password must be between 12 and 72 characters")
    String newPassword

) {}