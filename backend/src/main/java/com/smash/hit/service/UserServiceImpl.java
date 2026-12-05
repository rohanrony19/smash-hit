package com.smash.hit.service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Locale;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smash.hit.dto.AdminUserCreateRequest;
import com.smash.hit.dto.AdminUserResponse;
import com.smash.hit.dto.ChangePasswordRequest;
import com.smash.hit.dto.UserProfileResponse;
import com.smash.hit.dto.UserRegistrationRequest;
import com.smash.hit.dto.UserUpdateRequest;
import com.smash.hit.entity.Role;
import com.smash.hit.entity.User;
import com.smash.hit.exception.DuplicateEmailException;
import com.smash.hit.exception.ResourceNotFoundException;
import com.smash.hit.repository.PasswordResetOtpRepository;
import com.smash.hit.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final PasswordResetOtpRepository otpRepository;
	
	public UserServiceImpl(
	        UserRepository userRepository,
	        PasswordEncoder passwordEncoder,
	        PasswordResetOtpRepository otpRepository) {

	    this.userRepository = userRepository;
	    this.passwordEncoder = passwordEncoder;
	    this.otpRepository = otpRepository;
	}

	@Transactional
	@Override
	public UserProfileResponse registerUser(UserRegistrationRequest request) {

		String email = request.email()
				.trim().toLowerCase(Locale.ROOT);
		
		if(userRepository.existsByEmail(email)) {
			throw new DuplicateEmailException("Email already exists");
		}
		
		String password = request.password();
		
		if(password.getBytes(StandardCharsets.UTF_8).length > 72) {
			throw new IllegalArgumentException("Password must not exceed 72 bytes");
		}
		
		String hashedPassword = passwordEncoder.encode(password);
		
		User user = new User();
		
		user.setFullName(request.fullName().trim());
		user.setEmail(email);
		user.setPhoneNumber(request.phoneNumber());
		user.setPassword(hashedPassword);
		user.setRole(Role.CUSTOMER);
		user.setActive(true);
		
		User savedUser = userRepository.save(user);
		
		return new UserProfileResponse(
				savedUser.getId(),
				savedUser.getFullName(),
				savedUser.getEmail(),
				savedUser.getPhoneNumber(),
				savedUser.getRole().name()
				);
	}

	@Override
	@Transactional(readOnly = true)
	public UserProfileResponse getUserById(Long id) {

		User user = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found"));
		
		return new UserProfileResponse(
				user.getId(),
				user.getFullName(),
				user.getEmail(),
				user.getPhoneNumber(),
				user.getRole().name()
				);
	}

	@Override
	@Transactional(readOnly = true)
	public UserProfileResponse getUserByEmail(String email) {

	    String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

	    User user = userRepository.findByEmail(normalizedEmail)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    return new UserProfileResponse(
	            user.getId(),
	            user.getFullName(),
	            user.getEmail(),
	            user.getPhoneNumber(),
	            user.getRole().name()
	    );
	}
	
	@Override
	@Transactional(readOnly = true)
	@PreAuthorize("hasRole('ADMIN')")
	public Page<AdminUserResponse> getAllUsers(Pageable pageable) {

	    LocalDateTime now = LocalDateTime.now();

	    return userRepository.findAll(pageable).map(user ->
	        new AdminUserResponse(
	            user.getId(),
	            user.getFullName(),
	            user.getEmail(),
	            user.getPhoneNumber(),
	            user.getRole().name(),
	            user.isActive(),
	            user.getLoginAttempts(),
	            user.getLockUntil() != null &&
	                user.getLockUntil().isAfter(now),
	            user.getLockUntil()
	        )
	    );
	}
	
	@Override
	@Transactional
	public UserProfileResponse updateUser(
	        Long id, UserUpdateRequest request) {

	    User user = userRepository.findByIdForUpdate(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    user.setFullName(request.fullName().trim());
	    user.setPhoneNumber(request.phoneNumber());

	    return new UserProfileResponse(
	            user.getId(),
	            user.getFullName(),
	            user.getEmail(),
	            user.getPhoneNumber(),
	            user.getRole().name()
	    );
	}
	
	@Override
	@Transactional
	@PreAuthorize("hasRole('ADMIN')")
	public void deactivateUser(Long id) {

	    User user = userRepository.findByIdForUpdate(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    if (user.getRole() == Role.ADMIN) {
	        throw new IllegalArgumentException(
	                "Admin accounts cannot be deactivated");
	    }

	    if (user.isActive()) {
	        user.setActive(false);
	        user.setTokenVersion(user.getTokenVersion() + 1);

	        otpRepository.findByUserId(user.getId())
	                .ifPresent(otp -> otp.setUsed(true));
	    }
	}
	
	@Override
	@Transactional
	@PreAuthorize("hasRole('ADMIN')")
	public void activateUser(Long id) {

	    User user = userRepository.findByIdForUpdate(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    user.setActive(true);
	}
	
	@Override
	@Transactional
	@PreAuthorize("hasRole('ADMIN')")
	public UserProfileResponse createUserByAdmin(AdminUserCreateRequest request) {

	    if (request.role() != Role.ADMIN && request.role() != Role.COACH) {
	        throw new IllegalArgumentException("Invalid role");
	    }

	    String email = request.email().trim().toLowerCase(Locale.ROOT);

	    if (userRepository.existsByEmail(email)) {
	        throw new DuplicateEmailException("Email already exists");
	    }

	    if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
	        throw new IllegalArgumentException("Password exceeds 72 bytes");
	    }

	    User user = new User();

	    user.setFullName(request.fullName().trim());
	    user.setEmail(email);
	    user.setPhoneNumber(request.phoneNumber());
	    user.setPassword(passwordEncoder.encode(request.password()));
	    user.setRole(request.role());
	    user.setActive(true);

	    User savedUser = userRepository.save(user);

	    return new UserProfileResponse(
	            savedUser.getId(),
	            savedUser.getFullName(),
	            savedUser.getEmail(),
	            savedUser.getPhoneNumber(),
	            savedUser.getRole().name()
	    );
	}
	
	@Override
	@Transactional
	public void changePassword(String email, ChangePasswordRequest request) {

	    User user = userRepository.findByEmailForUpdate(email)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("User not found"));

	    if (!user.isActive()) {
	        throw new IllegalArgumentException("Account is inactive");
	    }

	    if (request.currentPassword().getBytes(StandardCharsets.UTF_8).length > 72 ||
	        !passwordEncoder.matches(request.currentPassword(), user.getPassword())) {

	        throw new IllegalArgumentException("Current password is incorrect");
	    }

	    if (request.newPassword().getBytes(StandardCharsets.UTF_8).length > 72) {
	        throw new IllegalArgumentException("Password exceeds 72 bytes");
	    }

	    if (passwordEncoder.matches(request.newPassword(), user.getPassword())) {
	        throw new IllegalArgumentException(
	                "New password must be different from current password");
	    }

	    user.setPassword(passwordEncoder.encode(request.newPassword()));
	    user.setTokenVersion(user.getTokenVersion() + 1);
	    otpRepository.findByUserId(user.getId())
        .ifPresent(otp -> otp.setUsed(true));
	}
}
