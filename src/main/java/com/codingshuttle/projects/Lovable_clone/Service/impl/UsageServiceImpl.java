package com.codingshuttle.projects.Lovable_clone.Service.impl;

import com.codingshuttle.projects.Lovable_clone.Service.UsageService;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.PlanLimitResponse;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.UsageTodayResponse;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsage(Long userId) {
        return null;
    }

    @Override
    public PlanLimitResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}
