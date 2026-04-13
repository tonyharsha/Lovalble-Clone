package com.codingshuttle.projects.Lovable_clone.Service;

import com.codingshuttle.projects.Lovable_clone.dto.subscription.PlanResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface PlanService {
    List<PlanResponse> getAllPlans();
}
