package com.smash.hit.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@ManyToOne
	@JoinColumn(name = "court_id")
	private Court court;
	
	private LocalDate bookingDate;
	
	private LocalTime startTime;
	
	private LocalTime endTime;
	
	private LocalDateTime holdExpiresAt;
	
	private BigDecimal totalAmount;
	
	@Enumerated(EnumType.STRING)
	private BookingType bookingType;
	
	@Enumerated(EnumType.STRING)
	private BookingStatus status;
}
