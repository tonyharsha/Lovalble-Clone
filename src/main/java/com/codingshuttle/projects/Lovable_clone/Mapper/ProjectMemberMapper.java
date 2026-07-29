package com.codingshuttle.projects.Lovable_clone.Mapper;


import com.codingshuttle.projects.Lovable_clone.Entity.ProjectMember;
import com.codingshuttle.projects.Lovable_clone.Entity.User;
import com.codingshuttle.projects.Lovable_clone.dto.member.MemberResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {

    @Mapping(target = "userId", source = "id")
    @Mapping(target = "projectRole",constant = "OWNER")
    MemberResponse toProjectMemberResponseFromOwner(User user);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "name", source = "user.name")
    MemberResponse toProjectMemberResponseFromMember(ProjectMember projectMember);
}
