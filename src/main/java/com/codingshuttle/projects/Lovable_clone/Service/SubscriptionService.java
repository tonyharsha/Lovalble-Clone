package com.codingshuttle.projects.Lovable_clone.Service;

import com.codingshuttle.projects.Lovable_clone.dto.subscription.CheckoutRequest;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.CheckoutResponse;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.PortalResponse;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.SubscriptionResponse;
import org.jspecify.annotations.Nullable;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription();

    CheckoutResponse createCheckoutSessionUrl(Long userId, CheckoutRequest request);

    PortalResponse openCustomerPortel(Long userId);
}
