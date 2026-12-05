package com.smash.hit.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.smash.hit.dto.BlockedSlotRequest;
import com.smash.hit.dto.BlockedSlotResponse;
import com.smash.hit.dto.MessageResponse;
import com.smash.hit.service.BlockedSlotService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/blocked-slots")
@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasRole('ADMIN')")
public class BlockedSlotController {

    private final BlockedSlotService blockedSlotService;

    public BlockedSlotController(BlockedSlotService blockedSlotService) {
        this.blockedSlotService = blockedSlotService;
    }

    @PostMapping
    public ResponseEntity<BlockedSlotResponse> createBlockedSlot(
            @Valid @RequestBody BlockedSlotRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(blockedSlotService.createBlockedSlot(request));
    }

    @GetMapping("/date")
    public ResponseEntity<List<BlockedSlotResponse>> getByDate(
            @RequestParam LocalDate date) {

        return ResponseEntity.ok(
                blockedSlotService.getBlockedSlotsByDate(date));
    }

    @GetMapping("/court/{courtId}")
    public ResponseEntity<List<BlockedSlotResponse>> getByCourt(
            @PathVariable Long courtId) {

        return ResponseEntity.ok(
                blockedSlotService.getBlockedSlotsByCourt(courtId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteBlockedSlot(
            @PathVariable Long id) {

        blockedSlotService.deleteBlockedSlot(id);

        return ResponseEntity.ok(
                new MessageResponse("Blocked slot removed successfully"));
    }
}