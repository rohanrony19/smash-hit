package com.smash.hit.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.smash.hit.dto.BlockedSlotRequest;
import com.smash.hit.dto.BlockedSlotResponse;
import com.smash.hit.entity.BlockedSlot;
import com.smash.hit.entity.Court;
import com.smash.hit.exception.ResourceNotFoundException;
import com.smash.hit.repository.BlockedSlotRepository;
import com.smash.hit.repository.CourtRepository;

@Service
@PreAuthorize("hasRole('ADMIN')")
public class BlockedSlotServiceImpl implements BlockedSlotService {

    private final BlockedSlotRepository blockedSlotRepository;
    private final CourtRepository courtRepository;

    public BlockedSlotServiceImpl(
            BlockedSlotRepository blockedSlotRepository,
            CourtRepository courtRepository) {

        this.blockedSlotRepository = blockedSlotRepository;
        this.courtRepository = courtRepository;
    }

    @Override
    @Transactional
    public BlockedSlotResponse createBlockedSlot(
            BlockedSlotRequest request) {

        Court court = courtRepository.findById(request.courtId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Court not found"));

        if (!request.startTime().isBefore(request.endTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Start time must be before end time");
        }

        if (LocalDateTime.of(request.blockDate(), request.startTime())
                .isBefore(LocalDateTime.now())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Past time slots cannot be blocked");
        }

        boolean overlapping = blockedSlotRepository
                .findByCourt_IdAndBlockDate(
                        request.courtId(), request.blockDate())
                .stream()
                .anyMatch(slot ->
                        request.startTime().isBefore(slot.getEndTime())
                        && request.endTime().isAfter(slot.getStartTime()));

        if (overlapping) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Time slot is already blocked");
        }

        BlockedSlot slot = new BlockedSlot();

        slot.setCourt(court);
        slot.setBlockDate(request.blockDate());
        slot.setStartTime(request.startTime());
        slot.setEndTime(request.endTime());
        slot.setReason(request.reason().trim());

        return mapToResponse(blockedSlotRepository.save(slot));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BlockedSlotResponse> getBlockedSlotsByDate(
            LocalDate date) {

        return blockedSlotRepository.findByBlockDate(date)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BlockedSlotResponse> getBlockedSlotsByCourt(
            Long courtId) {

        return blockedSlotRepository.findByCourt_Id(courtId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public void deleteBlockedSlot(Long id) {

        BlockedSlot slot = blockedSlotRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Blocked slot not found"));

        blockedSlotRepository.delete(slot);
    }

    private BlockedSlotResponse mapToResponse(BlockedSlot slot) {

        return new BlockedSlotResponse(
                slot.getId(),
                slot.getCourt().getId(),
                slot.getCourt().getCourtName(),
                slot.getCourt().getCourtNumber(),
                slot.getBlockDate(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getReason()
        );
    }
}