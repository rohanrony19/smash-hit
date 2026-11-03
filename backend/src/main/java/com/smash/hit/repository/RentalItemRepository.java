package com.smash.hit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.RentalItem;

public interface RentalItemRepository extends JpaRepository<RentalItem, Long> {

    List<RentalItem> findByRental_Id(Long rentalId);

    List<RentalItem> findByEquipment_Id(Long equipmentId);
}