package com.codingshuttle.projects.Lovable_clone.Service;

import com.codingshuttle.projects.Lovable_clone.dto.auth.AuthResponse;
import com.codingshuttle.projects.Lovable_clone.dto.auth.LoginRequest;
import com.codingshuttle.projects.Lovable_clone.dto.auth.SignUpRequest;

public interface AuthService {
    AuthResponse signUp(SignUpRequest request);

    AuthResponse login(LoginRequest request);
}
