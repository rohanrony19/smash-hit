package com.smash.hit.service;

import com.smash.hit.dto.AuthenticationResponse;
import com.smash.hit.dto.UserLoginRequest;

public interface AuthenticationService {

    AuthenticationResponse login(UserLoginRequest request);
    
    void logout(String email);
}