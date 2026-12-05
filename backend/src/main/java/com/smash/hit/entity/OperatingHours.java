package com.smash.hit.entity;

import java.time.LocalTime;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.DayOfWeek;

@Entity
@Getter
@Setter
public class OperatingHours {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, unique = true)
	private DayOfWeek dayOfWeek;
	
	private LocalTime openingTime;
	
	private LocalTime closingTime;
	
	private boolean closed = false;
}
