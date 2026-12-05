package com.smash.hit.service;

import java.time.LocalDate;
import java.util.List;

import com.smash.hit.dto.BlockedSlotRequest;
import com.smash.hit.dto.BlockedSlotResponse;

public interface BlockedSlotService {

    BlockedSlotResponse createBlockedSlot(BlockedSlotRequest request);

    List<BlockedSlotResponse> getBlockedSlotsByDate(LocalDate date);

    List<BlockedSlotResponse> getBlockedSlotsByCourt(Long courtId);

    void deleteBlockedSlot(Long id);
}