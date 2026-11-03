package com.smash.hit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.Membership;

public interface MembershipRepository extends JpaRepository<Membership, Long> {

    List<Membership> findByUser_Id(Long userId);

    List<Membership> findByUser_IdAndActiveTrue(Long userId);

    List<Membership> findByMembershipPlan_Id(Long membershipPlanId);

    boolean existsByUser_IdAndActiveTrue(Long userId);
}