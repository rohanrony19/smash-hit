package com.smash.hit.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.BlockedSlot;

public interface BlockedSlotRepository extends JpaRepository<BlockedSlot, Long> {

    List<BlockedSlot> findByCourt_IdAndBlockDate(
            Long courtId,
            LocalDate blockDate
    );

    List<BlockedSlot> findByBlockDate(LocalDate blockDate);

    List<BlockedSlot> findByCourt_Id(Long courtId);
}