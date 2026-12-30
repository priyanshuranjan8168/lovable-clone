package com.coding.shuttle.lovable_clone.Service.impl;

import com.coding.shuttle.lovable_clone.Service.AuthService;
import com.coding.shuttle.lovable_clone.dto.auth.AuthResponse;
import com.coding.shuttle.lovable_clone.dto.auth.SignUpRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse signup(SignUpRequest request) {
        return null;
    }

    @Override
    public AuthResponse login() {
        return null;
    }
}
