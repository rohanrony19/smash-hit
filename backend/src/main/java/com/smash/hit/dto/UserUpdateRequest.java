package com.smash.hit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
		
		@NotBlank(message = "Full name is required")
	    @Size(min = 2, max = 100)
	    String fullName,

	    @NotBlank(message = "Phone number is required")
	    @Pattern(regexp = "^[0-9]{10}$",
	             message = "Phone number must contain 10 digits")
	    String phoneNumber
	    
		) {

}
