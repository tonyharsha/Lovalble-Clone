package com.codingshuttle.projects.Lovable_clone.Controller;

import com.codingshuttle.projects.Lovable_clone.Service.AuthService;
import com.codingshuttle.projects.Lovable_clone.Service.UserService;
import com.codingshuttle.projects.Lovable_clone.dto.auth.AuthResponse;
import com.codingshuttle.projects.Lovable_clone.dto.auth.LoginRequest;
import com.codingshuttle.projects.Lovable_clone.dto.auth.SignUpRequest;
import com.codingshuttle.projects.Lovable_clone.dto.auth.UserProfileReponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signUp(SignUpRequest request){
        return ResponseEntity.ok(authService.signUp(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileReponse> getProfile(){
        Long userId=1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }

}
