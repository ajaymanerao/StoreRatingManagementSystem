package com.storerating.service;

import com.storerating.dto.LoginRequest;
import com.storerating.dto.SignupRequest;

public interface AuthService {

    String register(SignupRequest request);

    String login(LoginRequest request);
}