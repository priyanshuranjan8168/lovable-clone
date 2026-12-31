package com.coding.shuttle.lovable_clone.Service;

import com.coding.shuttle.lovable_clone.dto.project.ProjectRequest;
import com.coding.shuttle.lovable_clone.dto.project.ProjectResponse;
import com.coding.shuttle.lovable_clone.dto.project.ProjectSummaryResponse;



import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects(Long userId);

    ProjectResponse getUSerProjectById(Long id, Long userId);

    ProjectResponse createProject(ProjectRequest request, Long userId);

    ProjectResponse updateProject(Long id, ProjectRequest request, Long userId);

    void softDelete(Long id, Long userId);
}
