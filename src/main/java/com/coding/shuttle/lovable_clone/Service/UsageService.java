package com.coding.shuttle.lovable_clone.Service;

import com.coding.shuttle.lovable_clone.dto.subscritpion.PlanLimitsResponse;
import com.coding.shuttle.lovable_clone.dto.subscritpion.UsageTodayResponse;


public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
