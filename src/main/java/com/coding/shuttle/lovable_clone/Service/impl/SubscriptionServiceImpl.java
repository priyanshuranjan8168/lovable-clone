package com.coding.shuttle.lovable_clone.Service.impl;

import com.coding.shuttle.lovable_clone.Service.SubscriptionService;
import com.coding.shuttle.lovable_clone.dto.subscritpion.CheckOutRequest;
import com.coding.shuttle.lovable_clone.dto.subscritpion.CheckoutResponse;
import com.coding.shuttle.lovable_clone.dto.subscritpion.PortalResponse;
import com.coding.shuttle.lovable_clone.dto.subscritpion.SubscriptionResponse;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSubscription(Long userId) {
        return null;
    }

    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckOutRequest request, Long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }
}
