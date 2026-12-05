package com.smash.hit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.smash.hit.dto.FacilityCreateRequest;
import com.smash.hit.dto.FacilityUpdateRequest;
import com.smash.hit.dto.FacilityDetailsResponse;
import com.smash.hit.service.FacilityService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/facility")
@SecurityRequirement(name = "bearerAuth")
public class FacilityController {

    private final FacilityService facilityService;

    public FacilityController(FacilityService facilityService) {
        this.facilityService = facilityService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FacilityDetailsResponse> createFacility(
            @Valid @RequestBody FacilityCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(facilityService.createFacility(request));
    }

    @GetMapping
    public ResponseEntity<FacilityDetailsResponse> getFacility() {

        return ResponseEntity.ok(facilityService.getFacility());
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FacilityDetailsResponse> updateFacility(
            @Valid @RequestBody FacilityUpdateRequest request) {

        return ResponseEntity.ok(
                facilityService.updateFacility(request));
    }
}