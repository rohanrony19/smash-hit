package com.smash.hit.controller;

import com.smash.hit.dto.AdminUserCreateRequest;
import com.smash.hit.dto.AdminUserResponse;
import com.smash.hit.dto.ChangePasswordRequest;
import com.smash.hit.dto.UserProfileResponse;
import com.smash.hit.dto.UserUpdateRequest;
import com.smash.hit.security.AccountLockService;
import com.smash.hit.service.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import com.smash.hit.dto.MessageResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@SecurityRequirement(name = "bearerAuth")
public class UserController {

	private final UserService userService;
	private final AccountLockService accountLockService;

	public UserController(UserService userService, AccountLockService accountLockService) {
		this.userService = userService;
		this.accountLockService = accountLockService;
	}

	@GetMapping("/me")
	public UserProfileResponse getProfile(Authentication authentication) {

		return userService.getUserByEmail(authentication.getName());
	}
	
	@PatchMapping("/unlock")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<MessageResponse> unlockAccount(
	        @RequestParam String email) {

	    accountLockService.unlockAccount(email);

	    return ResponseEntity.ok(
	            new MessageResponse("Account unlocked successfully"));
	}
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<UserProfileResponse> createUserByAdmin(
	        @Valid @RequestBody AdminUserCreateRequest request) {

	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(userService.createUserByAdmin(request));
	}
	
	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Page<AdminUserResponse>> getAllUsers(
	        @PageableDefault(size = 20, sort = "id") Pageable pageable) {

	    return ResponseEntity.ok(userService.getAllUsers(pageable));
	}
	
	@PatchMapping("/{id}/deactivate")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<MessageResponse> deactivateUser(
	        @PathVariable Long id) {

	    userService.deactivateUser(id);

	    return ResponseEntity.ok(
	            new MessageResponse("Account deactivated successfully"));
	}
	
	@PatchMapping("/{id}/activate")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<MessageResponse> activateUser(
	        @PathVariable Long id) {

	    userService.activateUser(id);

	    return ResponseEntity.ok(
	            new MessageResponse("Account activated successfully"));
	}
	
	@PatchMapping("/me")
	public ResponseEntity<UserProfileResponse> updateProfile(
	        Authentication authentication,
	        @Valid @RequestBody UserUpdateRequest request) {

	    UserProfileResponse user =
	            userService.getUserByEmail(authentication.getName());

	    return ResponseEntity.ok(
	            userService.updateUser(user.id(), request)
	    );
	}
	
	@PatchMapping("/me/password")
	public ResponseEntity<MessageResponse> changePassword(
	        Authentication authentication,
	        @Valid @RequestBody ChangePasswordRequest request) {

	    userService.changePassword(authentication.getName(), request);

	    return ResponseEntity.ok(
	            new MessageResponse("Password changed successfully"));
	}
}