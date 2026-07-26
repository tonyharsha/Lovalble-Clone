package com.codingshuttle.projects.Lovable_clone.Service.impl;

import com.codingshuttle.projects.Lovable_clone.Service.ProjectMemberService;
import com.codingshuttle.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.codingshuttle.projects.Lovable_clone.dto.member.MemberResponse;
import com.codingshuttle.projects.Lovable_clone.dto.member.UpdateMemberRoleRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectMemberServiceImpl implements ProjectMemberService {
    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        return List.of();
    }

    @Override
    public MemberResponse inviteMember(long projectId, InviteMemberRequest request, Long userId) {
        return null;
    }

    @Override
    public MemberResponse updateMember(long projectId, long memberId, UpdateMemberRoleRequest request, Long userId) {
        return null;
    }

    @Override
    public MemberResponse deleteMember(long projectId, long memberId, Long userId) {
        return null;
    }
}
