package com.codingshuttle.projects.Lovable_clone.dto.subscription;

public record PlanResponse(Long id,
        String name,
        String stripPriceId,
        Integer maxProjects,
        Integer maxTokensPerDay,
        Integer maxPreviews,
        Boolean unlimitedAi,
        String price) {
}
