package com.smash.hit.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MembershipPlan {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String planName;
	
	private int durationInDays;
	
	private BigDecimal price;
	
	private BigDecimal discountPercentage;
	
	private boolean active = true;
}
