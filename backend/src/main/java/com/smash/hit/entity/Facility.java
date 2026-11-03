package com.smash.hit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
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
}
