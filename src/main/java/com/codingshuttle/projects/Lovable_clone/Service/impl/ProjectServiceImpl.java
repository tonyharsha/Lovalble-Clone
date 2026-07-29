package com.codingshuttle.projects.Lovable_clone.Service.impl;

import com.codingshuttle.projects.Lovable_clone.Entity.Project;
import com.codingshuttle.projects.Lovable_clone.Entity.User;
import com.codingshuttle.projects.Lovable_clone.Mapper.ProjectMapper;
import com.codingshuttle.projects.Lovable_clone.Repository.ProjectRepository;
import com.codingshuttle.projects.Lovable_clone.Repository.UserRepository;
import com.codingshuttle.projects.Lovable_clone.Service.ProjectService;
import com.codingshuttle.projects.Lovable_clone.dto.project.ProjectRequest;
import com.codingshuttle.projects.Lovable_clone.dto.project.ProjectResponse;
import com.codingshuttle.projects.Lovable_clone.dto.project.ProjectSummaryResponse;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    ProjectRepository projectRepository;
    UserRepository userRepository;
    ProjectMapper projectMapper;

    @Override
    public ProjectResponse createProject(ProjectRequest request, Long userId) {
        User owner=userRepository.findById(userId).orElseThrow();

        Project project=Project.builder()
                .name(request.name())
                .owner(owner)
                .isPublic(false)
                .build();

        project=projectRepository.save(project);
        return projectMapper.toProjectResponse(project);

    }

    @Override
    public List<ProjectSummaryResponse> getUserProjects(Long userId) {
        var projects=projectRepository.findAllAccessibleProjectsByUserId(userId);
        return projectMapper.toProjectSummaryResponseList(projects);
    }

    @Override
    public ProjectResponse getUserProjectById(Long id, Long userId) {
        var project=getAccessibleProjectById(id,userId);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id, ProjectRequest request, Long userId) {
        Project project=getAccessibleProjectById(id,userId);
        project.setName(request.name());
        project=projectRepository.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public void softDelete(Long id, Long userId) {
        Project project=getAccessibleProjectById(id,userId);
        if(!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("User is not the owner of the project");
        }

        project.setDeletedAt(Instant.now());
        projectRepository.save(project);
    }

    //Internal method

    public Project getAccessibleProjectById(Long id, Long userId){
        return projectRepository.findAccessibleProjectById(id,userId).orElseThrow();
    }
}
