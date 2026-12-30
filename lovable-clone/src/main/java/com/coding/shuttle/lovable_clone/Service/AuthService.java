package com.coding.shuttle.lovable_clone.Service;


import com.coding.shuttle.lovable_clone.dto.auth.AuthResponse;
import com.coding.shuttle.lovable_clone.dto.auth.SignUpRequest;

public interface AuthService {
    AuthResponse signup(SignUpRequest request);

    AuthResponse login();
}
