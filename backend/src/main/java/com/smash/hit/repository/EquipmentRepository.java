package com.smash.hit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.Equipment;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    List<Equipment> findByActiveTrue();

    Optional<Equipment> findByEquipmentName(String equipmentName);

    List<Equipment> findByAvailableQuantityGreaterThanAndActiveTrue(int quantity);

    boolean existsByEquipmentName(String equipmentName);
}