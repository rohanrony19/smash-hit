package com.smash.hit.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.smash.hit.dto.CourtCreateRequest;
import com.smash.hit.dto.CourtDetailsResponse;
import com.smash.hit.dto.CourtUpdateRequest;
import com.smash.hit.service.CourtService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/courts")
@SecurityRequirement(name = "bearerAuth")
public class CourtController {

    private final CourtService courtService;

    public CourtController(CourtService courtService) {
        this.courtService = courtService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CourtDetailsResponse> createCourt(
            @Valid @RequestBody CourtCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courtService.createCourt(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourtDetailsResponse> getCourtById(
            @PathVariable Long id) {

        return ResponseEntity.ok(courtService.getCourtById(id));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<CourtDetailsResponse>> getAllCourts() {

        return ResponseEntity.ok(courtService.getAllCourts());
    }

    @GetMapping("/active")
    public ResponseEntity<List<CourtDetailsResponse>> getActiveCourts() {

        return ResponseEntity.ok(courtService.getActiveCourts());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CourtDetailsResponse> updateCourt(
            @PathVariable Long id,
            @Valid @RequestBody CourtUpdateRequest request) {

        return ResponseEntity.ok(courtService.updateCourt(id, request));
    }
}