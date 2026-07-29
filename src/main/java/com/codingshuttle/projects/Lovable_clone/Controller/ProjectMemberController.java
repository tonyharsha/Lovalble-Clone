package com.codingshuttle.projects.Lovable_clone.Controller;

import com.codingshuttle.projects.Lovable_clone.Entity.ProjectMember;
import com.codingshuttle.projects.Lovable_clone.Service.ProjectMemberService;
import com.codingshuttle.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.codingshuttle.projects.Lovable_clone.dto.member.MemberResponse;
import com.codingshuttle.projects.Lovable_clone.dto.member.UpdateMemberRoleRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/projects/{projectId}/members")
@RequiredArgsConstructor
@RestController
public class ProjectMemberController {

    private final ProjectMemberService projectMemberService;

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getProjectMembers(@PathVariable Long projectId){
        Long userId=1L;
        return ResponseEntity.ok(projectMemberService.getProjectMembers(projectId,userId));
    }

    @PostMapping
    public ResponseEntity<MemberResponse> inviteMember(@PathVariable long projectId,
                                                       @RequestBody InviteMemberRequest request){
        Long userId=1L;
        return ResponseEntity.status(HttpStatus.CREATED).body(projectMemberService.inviteMember
                (projectId,request,userId));
    }

    @PatchMapping("/{memberId}")
    public ResponseEntity<MemberResponse> updateMember(@PathVariable long projectId,@PathVariable long memberId,
                                                       @RequestBody UpdateMemberRoleRequest request){
        Long userId=1L;
        return ResponseEntity.ok(projectMemberService.updateMember(projectId,memberId,request,userId));
    }


    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> deleteMember(@PathVariable long projectId,@PathVariable long memberId){
        Long userId=1L;
        projectMemberService.deleteMember(projectId,memberId,userId);
        return ResponseEntity.notFound().build();
    }

}
