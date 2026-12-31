package com.coding.shuttle.lovable_clone.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user) {

}
