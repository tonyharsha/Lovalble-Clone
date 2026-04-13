package com.codingshuttle.projects.Lovable_clone.Service;

import com.codingshuttle.projects.Lovable_clone.Entity.ProjectMember;
import com.codingshuttle.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.codingshuttle.projects.Lovable_clone.dto.member.MemberResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ProjectMemberService {
    List<ProjectMember> getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMember(long projectId, long memberId, InviteMemberRequest request, Long userId);

    MemberResponse deleteMember(long projectId, long memberId, Long userId);
}
