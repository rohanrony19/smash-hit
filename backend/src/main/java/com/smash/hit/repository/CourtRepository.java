package com.smash.hit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.Court;

public interface CourtRepository extends JpaRepository<Court, Long>{

	List<Court> findByActiveTrue();
	
	boolean existsByCourtNumber(int courtNumber);
	
	boolean existsByCourtNumberAndIdNot(int courtNumber, Long id);
}
