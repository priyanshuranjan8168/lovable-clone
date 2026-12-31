package com.coding.shuttle.lovable_clone.Service.impl;

import com.coding.shuttle.lovable_clone.Service.UsageService;
import com.coding.shuttle.lovable_clone.dto.subscritpion.PlanLimitsResponse;
import com.coding.shuttle.lovable_clone.dto.subscritpion.UsageTodayResponse;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}
