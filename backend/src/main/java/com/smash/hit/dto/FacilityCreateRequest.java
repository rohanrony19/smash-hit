package com.smash.hit.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record FacilityCreateRequest(

    @NotBlank(message = "Facility name is required")
    String facilityName,

    @NotBlank(message = "Owner name is required")
    String ownerName,

    @NotBlank(message = "Address is required")
    String address,

    @NotBlank(message = "City is required")
    String city,

    @NotBlank(message = "State is required")
    String state,

    @NotBlank(message = "Postal code is required")
    String postalCode,

    @NotBlank(message = "Phone number is required")
    String phoneNumber,

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    String email

) {}