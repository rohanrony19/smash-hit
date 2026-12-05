package com.smash.hit.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.smash.hit.dto.FacilityOperatingHoursResponse;
import com.smash.hit.dto.FacilityOperatingHoursUpdateRequest;
import com.smash.hit.service.OperatingHoursService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/facility/operating-hours")
@SecurityRequirement(name = "bearerAuth")
public class OperatingHoursController {

    private final OperatingHoursService operatingHoursService;

    public OperatingHoursController(
            OperatingHoursService operatingHoursService) {
        this.operatingHoursService = operatingHoursService;
    }

    @GetMapping
    public ResponseEntity<List<FacilityOperatingHoursResponse>>
            getOperatingHours() {

        return ResponseEntity.ok(
                operatingHoursService.getOperatingHours());
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FacilityOperatingHoursResponse>
            updateOperatingHours(
                @Valid @RequestBody
                FacilityOperatingHoursUpdateRequest request) {

        return ResponseEntity.ok(
                operatingHoursService.updateOperatingHours(request));
    }
}