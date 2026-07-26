package com.codingshuttle.projects.Lovable_clone.Service.impl;

import com.codingshuttle.projects.Lovable_clone.Service.SubscriptionService;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.CheckoutRequest;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.CheckoutResponse;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.PortalResponse;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.SubscriptionResponse;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSubscription() {
        return null;
    }

    @Override
    public CheckoutResponse createCheckoutSessionUrl(Long userId, CheckoutRequest request) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortel(Long userId) {
        return null;
    }
}
