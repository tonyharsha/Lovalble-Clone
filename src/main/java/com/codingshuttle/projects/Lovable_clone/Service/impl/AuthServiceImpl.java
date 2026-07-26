package com.codingshuttle.projects.Lovable_clone.Service.impl;

import com.codingshuttle.projects.Lovable_clone.Service.AuthService;
import com.codingshuttle.projects.Lovable_clone.dto.auth.AuthResponse;
import com.codingshuttle.projects.Lovable_clone.dto.auth.LoginRequest;
import com.codingshuttle.projects.Lovable_clone.dto.auth.SignUpRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse signUp(SignUpRequest request) {
        return null;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
