package com.codingshuttle.projects.Lovable_clone.Service.impl;

import com.codingshuttle.projects.Lovable_clone.Entity.Project;
import com.codingshuttle.projects.Lovable_clone.Entity.ProjectMember;
import com.codingshuttle.projects.Lovable_clone.Entity.ProjectMemberId;
import com.codingshuttle.projects.Lovable_clone.Entity.User;
import com.codingshuttle.projects.Lovable_clone.Mapper.ProjectMemberMapper;
import com.codingshuttle.projects.Lovable_clone.Repository.ProjectMemberRepository;
import com.codingshuttle.projects.Lovable_clone.Repository.ProjectRepository;
import com.codingshuttle.projects.Lovable_clone.Repository.UserRepository;
import com.codingshuttle.projects.Lovable_clone.Service.ProjectMemberService;
import com.codingshuttle.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.codingshuttle.projects.Lovable_clone.dto.member.MemberResponse;
import com.codingshuttle.projects.Lovable_clone.dto.member.UpdateMemberRoleRequest;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Service
@Transactional
public class ProjectMemberServiceImpl implements ProjectMemberService {

    ProjectMemberRepository projectMemberRepository;
    ProjectRepository projectRepository;
    ProjectMemberMapper projectMemberMapper;
    UserRepository userRepository;

    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);

        List<MemberResponse> memberResponseList = new ArrayList<>();

        memberResponseList.add(projectMemberMapper.toProjectMemberResponseFromOwner(project.getOwner()));

        memberResponseList.addAll(projectMemberRepository.findByIdProjectId(projectId).stream().
                map(projectMemberMapper::toProjectMemberResponseFromMember)
                .toList());

        return memberResponseList;
    }

    @Override
    public MemberResponse inviteMember(long projectId, InviteMemberRequest request, Long userId) {
        Project project= getAccessibleProjectById(projectId,userId);;

        if(!project.getOwner().getId().equals(userId)){
            throw new RuntimeException("Only project owner can invite members");
        }

        User invitee=userRepository.findByEmail(request.email()).orElseThrow();

        if(invitee.getId().equals(userId)){
            throw new RuntimeException("Owner cannot invite themselves");
        }

        ProjectMemberId projectMemberId=new ProjectMemberId(projectId,invitee.getId());

        if(projectMemberRepository.existsById(projectMemberId)){
            throw new RuntimeException("User is already a member of the project");
        }

        ProjectMember projectMember=ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(invitee)
                .projectRole(request.role())
                .invitedAt(Instant.now())
                .build();

        projectMember=projectMemberRepository.save(projectMember);

        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public MemberResponse updateMember(long projectId, long memberId, UpdateMemberRoleRequest request, Long userId) {
        Project project= getAccessibleProjectById(projectId,userId);;

        if(!project.getOwner().getId().equals(userId)){
            throw new RuntimeException("Only project owner can edit Roles");
        }

        ProjectMemberId projectMemberId=new ProjectMemberId(projectId,memberId);

        ProjectMember projectMember=projectMemberRepository.findById(projectMemberId).orElseThrow();
        projectMember.setProjectRole(request.role());
        projectMember=projectMemberRepository.save(projectMember);
        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public void deleteMember(long projectId, long memberId, Long userId) {
        Project project= getAccessibleProjectById(projectId,userId);

        if(!project.getOwner().getId().equals(userId)){
            throw new RuntimeException("Only project owner can Remove members");
        }

        ProjectMemberId projectMemberId=new ProjectMemberId(projectId,memberId);

        if(!projectMemberRepository.existsById(projectMemberId)){
            throw new RuntimeException("User is not a member of the project");
        }
        projectMemberRepository.deleteById(projectMemberId);
    }

    //Internal method

    public Project getAccessibleProjectById(Long id, Long userId) {
        return projectRepository.findAccessibleProjectById(id, userId).orElseThrow();
    }
}
