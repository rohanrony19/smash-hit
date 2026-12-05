package com.smash.hit.entity;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(check = @CheckConstraint(
        constraint = "singleton_key = 1"
))
public class Facility {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String facilityName;
	
	private String ownerName;
	
	private String address;
	
	private String city;
	
	private String state;
	
	private String postalCode;
	
	private String phoneNumber;
	
	private String email;
	
	@Column(name = "singleton_key",
	        nullable = false,
	        unique = true,
	        updatable = false)
	private int singletonKey = 1;
}
