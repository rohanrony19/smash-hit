package com.smash.hit.service;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smash.hit.dto.AuthenticationResponse;
import com.smash.hit.dto.UserLoginRequest;
import com.smash.hit.dto.UserProfileResponse;
import com.smash.hit.entity.User;
import com.smash.hit.repository.UserRepository;
import com.smash.hit.security.AccountLockService;
import com.smash.hit.security.JwtService;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final AccountLockService accountLockService;

    public AuthenticationServiceImpl(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserRepository userRepository,
            AccountLockService accountLockService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.accountLockService = accountLockService;
    }

    @Override
    public AuthenticationResponse login(UserLoginRequest request) {

        String email = request.email().trim().toLowerCase(Locale.ROOT);
        String password = request.password();

        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BadCredentialsException("Invalid credentials");
        }

        if (accountLockService.isLocked(email)) {
            throw new BadCredentialsException("Invalid credentials");
        }

        long tokenVersion = userRepository.findByEmail(email)
                .map(User::getTokenVersion)
                .orElse(-1L);
        
        Authentication authentication;

        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );
        } catch (BadCredentialsException ex) {
            accountLockService.loginFailed(email);
            throw ex;
        }

        accountLockService.loginSucceeded(email);

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new BadCredentialsException("Invalid credentials"));

        if (!user.isActive() || user.getTokenVersion() != tokenVersion) {
            throw new BadCredentialsException("Invalid credentials");
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole().name(),
                user.getTokenVersion()
        );

        UserProfileResponse profile = new UserProfileResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getRole().name()
        );

        return new AuthenticationResponse(
                token,
                "Bearer",
                jwtService.getExpiration(),
                profile
        );
    }
    
    @Override
    @Transactional
    public void logout(String email) {

        User user = userRepository.findByEmailForUpdate(email)
                .orElseThrow(() ->
                        new BadCredentialsException("Invalid credentials"));

        user.setTokenVersion(user.getTokenVersion() + 1);
    }
}
