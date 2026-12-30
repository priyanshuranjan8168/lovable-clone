package com.coding.shuttle.lovable_clone.controller;

import com.coding.shuttle.lovable_clone.Service.AuthService;
import com.coding.shuttle.lovable_clone.Service.UserService;
import com.coding.shuttle.lovable_clone.dto.auth.AuthResponse;
import com.coding.shuttle.lovable_clone.dto.auth.LoginRequest;
import com.coding.shuttle.lovable_clone.dto.auth.SignUpRequest;
import com.coding.shuttle.lovable_clone.dto.auth.UserProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signUp(@RequestBody SignUpRequest request){
         return ResponseEntity.ok(authService.signup(request));
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
        return ResponseEntity.ok(authService.login());
    }
    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getProfile(){
        Long userId=1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }



}
