package com.coding.shuttle.lovable_clone.Service.impl;
import com.coding.shuttle.lovable_clone.Service.ProjectService;
import com.coding.shuttle.lovable_clone.dto.project.ProjectRequest;
import com.coding.shuttle.lovable_clone.dto.project.ProjectResponse;
import com.coding.shuttle.lovable_clone.dto.project.ProjectSummaryResponse;
import com.coding.shuttle.lovable_clone.entity.Project;
import com.coding.shuttle.lovable_clone.entity.User;
import com.coding.shuttle.lovable_clone.mapper.ProjectMapper;
import com.coding.shuttle.lovable_clone.repository.ProjectRepository;
import com.coding.shuttle.lovable_clone.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@Transactional
public class ProjectServiceImpl implements ProjectService {

    ProjectRepository projectRepository;
    UserRepository userRepository;
    ProjectMapper projectMapper;

    @Override
    public List<ProjectSummaryResponse> getUserProjects(Long userId) {
       var projects=projectRepository.findAllAccessibleByUser(userId);
       return projectMapper.toProjectSummaryResponse(projects);
    }

    @Override
    public ProjectResponse getUSerProjectById(Long id, Long userId) {
        return null;
    }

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
    public ProjectService updateProject(Long id, ProjectRequest request, Long userId) {
        return null;
    }

    @Override
    public void softDelete(Long id, Long userId) {

    }
}
