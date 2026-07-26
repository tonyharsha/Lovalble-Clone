package com.codingshuttle.projects.Lovable_clone.Controller;

import com.codingshuttle.projects.Lovable_clone.Service.AuthService;
import com.codingshuttle.projects.Lovable_clone.Service.UserService;
import com.codingshuttle.projects.Lovable_clone.dto.auth.AuthResponse;
import com.codingshuttle.projects.Lovable_clone.dto.auth.LoginRequest;
import com.codingshuttle.projects.Lovable_clone.dto.auth.SignUpRequest;
import com.codingshuttle.projects.Lovable_clone.dto.auth.UserProfileReponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true ,level = AccessLevel.PRIVATE)
public class AuthController {

    AuthService authService;
    UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signUp(@RequestBody SignUpRequest request){
        return ResponseEntity.ok(authService.signUp(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileReponse> getProfile(){
        Long userId=1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }

}
