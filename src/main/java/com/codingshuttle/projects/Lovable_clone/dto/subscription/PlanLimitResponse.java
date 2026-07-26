package com.codingshuttle.projects.Lovable_clone.dto.subscription;

public record PlanLimitResponse(
        String planName,
        Integer maxTokensPerDay,
        Integer maxProjects,
        Boolean unlimitAi
) {
}
