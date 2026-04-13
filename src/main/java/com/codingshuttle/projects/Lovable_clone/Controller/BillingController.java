package com.codingshuttle.projects.Lovable_clone.Controller;


import com.codingshuttle.projects.Lovable_clone.Service.PlanService;
import com.codingshuttle.projects.Lovable_clone.Service.SubscriptionService;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequiredArgsConstructor
@RestController
public class BillingController {

    private final PlanService planService;
    private final SubscriptionService subscriptionService;

    @GetMapping("/api/plans")
    public ResponseEntity<List<PlanResponse>> getAllPlans(){
        return ResponseEntity.ok(planService.getAllPlans());
    }

    @GetMapping("/api/me/subscription")
    public ResponseEntity<SubscriptionResponse> getMySubscription(){
        Long userId=1L;
        return ResponseEntity.ok(subscriptionService.getCurrentSubscription());
    }


    @PostMapping("/api/strip/checkout")
    public ResponseEntity<CheckoutResponse> createCheckoutResponse(@RequestBody CheckoutRequest request){
        Long userId=1L;
        return ResponseEntity.ok(subscriptionService.createCheckoutSessionUrl(userId,request));
    }

    public ResponseEntity<PortalResponse> openCustomerPortel(){
        Long userId =1L;
        return ResponseEntity.ok(subscriptionService.openCustomerPortel(userId));
    }
}
