package com.codingshuttle.projects.Lovable_clone.dto.member;

import com.codingshuttle.projects.Lovable_clone.Enums.ProjectRole;

public record InviteMemberRequest(String email, ProjectRole role) {
}
