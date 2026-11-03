package com.smash.hit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.Facility;

public interface FacilityRepository extends JpaRepository<Facility, Long> {

}