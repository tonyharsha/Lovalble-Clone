package com.codingshuttle.projects.Lovable_clone.Service.impl;

import com.codingshuttle.projects.Lovable_clone.Service.PlanService;
import com.codingshuttle.projects.Lovable_clone.dto.subscription.PlanResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> getAllPlans() {
        return List.of();
    }
}
