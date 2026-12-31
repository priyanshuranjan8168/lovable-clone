package com.coding.shuttle.lovable_clone.Service;

import com.coding.shuttle.lovable_clone.dto.subscritpion.CheckOutRequest;
import com.coding.shuttle.lovable_clone.dto.subscritpion.CheckoutResponse;
import com.coding.shuttle.lovable_clone.dto.subscritpion.PortalResponse;
import com.coding.shuttle.lovable_clone.dto.subscritpion.SubscriptionResponse;



public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckOutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
