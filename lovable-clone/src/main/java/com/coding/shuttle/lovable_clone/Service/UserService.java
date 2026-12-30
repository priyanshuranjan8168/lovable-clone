package com.coding.shuttle.lovable_clone.Service;

import com.coding.shuttle.lovable_clone.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);

}
