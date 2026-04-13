package com.codingshuttle.projects.Lovable_clone.dto.subscription;

public record PlanLimitResponse(
        String planName,
        int maxTokensPerDay,
        int maxProjects,
        boolean unlimitAi
) {
}
