package com.smash.hit.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CoachUpdateRequest(

    @NotBlank(message = "Coach name is required")
    String coachName,

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must contain exactly 10 digits")
    String phoneNumber,

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    String email,

    @NotNull(message = "Experience is required")
    @Min(value = 0, message = "Experience cannot be negative")
    Integer experienceYears,

    @NotBlank(message = "Specialization is required")
    String specialization,

    @NotNull(message = "Active status is required")
    Boolean active

) {}