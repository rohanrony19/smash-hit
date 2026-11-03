package com.smash.hit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.MembershipPlan;

public interface MembershipPlanRepository extends JpaRepository<MembershipPlan, Long>{

	List<MembershipPlan> findByActiveTrue();
	
	Optional<MembershipPlan> findByPlanName(String planName);
	
	boolean existsByPlanName(String planName);
	
}
