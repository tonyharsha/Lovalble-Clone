package com.codingshuttle.projects.Lovable_clone.Service;

import com.codingshuttle.projects.Lovable_clone.dto.project.ProjectRequest;
import com.codingshuttle.projects.Lovable_clone.dto.project.ProjectResponse;
import com.codingshuttle.projects.Lovable_clone.dto.project.ProjectSummaryResponse;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects(Long userId);

    ProjectResponse getUserProjectById(Long id, Long userId);

    ProjectResponse createProject(ProjectRequest request, Long userId);

    ProjectResponse updateProject(Long id, ProjectRequest request, Long userId);

    void softDelete(Long id, Long userId);
}
