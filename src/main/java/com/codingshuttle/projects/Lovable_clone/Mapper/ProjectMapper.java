package com.codingshuttle.projects.Lovable_clone.Mapper;

import com.codingshuttle.projects.Lovable_clone.Entity.Project;
import com.codingshuttle.projects.Lovable_clone.dto.project.ProjectResponse;
import com.codingshuttle.projects.Lovable_clone.dto.project.ProjectSummaryResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);

    List<ProjectSummaryResponse> toProjectSummaryResponseList(List<Project> projects);
}
