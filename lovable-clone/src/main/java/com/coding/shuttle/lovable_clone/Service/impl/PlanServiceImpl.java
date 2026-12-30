package com.coding.shuttle.lovable_clone.Service.impl;

import com.coding.shuttle.lovable_clone.Service.PlanService;
import com.coding.shuttle.lovable_clone.dto.subscritpion.PlanResponse;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of();
    }
}
