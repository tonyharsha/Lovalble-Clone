package com.codingshuttle.projects.Lovable_clone.dto.project;

import com.codingshuttle.projects.Lovable_clone.dto.auth.UserProfileReponse;

import java.time.Instant;

public record ProjectResponse(Long id, String name, Instant createdAt, Instant updatedAt, UserProfileReponse owner) {
}
