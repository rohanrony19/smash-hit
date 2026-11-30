package com.smash.hit.dto;

import com.smash.hit.entity.Role;

import jakarta.validation.constraints.*;

public record AdminUserCreateRequest(

    @NotBlank
    @Size(min = 2, max = 100)
    String fullName,

    @NotBlank
    @Email
    String email,

    @NotBlank
    @Pattern(regexp = "\\d{10}")
    String phoneNumber,

    @NotBlank
    @Size(min = 12, max = 72, message = "Password must be between 12 and 72 characters")
    String password,

    @NotNull
    Role role

) {}