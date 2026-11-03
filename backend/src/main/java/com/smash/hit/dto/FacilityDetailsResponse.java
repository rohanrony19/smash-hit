package com.smash.hit.dto;

public record FacilityDetailsResponse(

    Long facilityId,
    String facilityName,
    String ownerName,
    String address,
    String city,
    String state,
    String postalCode,
    String phoneNumber,
    String email

) {}