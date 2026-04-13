package com.codingshuttle.projects.Lovable_clone.dto.member;

import com.codingshuttle.projects.Lovable_clone.Enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(Long userId, String email, String name,
                             String avatarUrl, ProjectRole role, Instant invitedAt) {
}
