package com.smash.hit.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.smash.hit.dto.AdminUserCreateRequest;
import com.smash.hit.dto.AdminUserResponse;
import com.smash.hit.dto.ChangePasswordRequest;
import com.smash.hit.dto.UserProfileResponse;
import com.smash.hit.dto.UserRegistrationRequest;
import com.smash.hit.dto.UserUpdateRequest;

public interface UserService {
	
	UserProfileResponse registerUser(UserRegistrationRequest request);
	
	UserProfileResponse getUserById(Long id);
	
	UserProfileResponse getUserByEmail(String email);
	
	Page<AdminUserResponse> getAllUsers(Pageable pageable);
	
	UserProfileResponse updateUser(Long id, UserUpdateRequest request);
	
	void deactivateUser(Long id);
	
	void activateUser(Long id);
	
	UserProfileResponse createUserByAdmin(AdminUserCreateRequest request);
	
	void changePassword(String email, ChangePasswordRequest request);
}
