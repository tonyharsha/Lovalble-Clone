package com.codingshuttle.projects.Lovable_clone.dto.subscription;

public record UsageTodayResponse(Integer tokenUsed,
                                 Integer tokenLimit,
                                 Integer previewsRunning,
                                 Integer previewsLimit) {
}
