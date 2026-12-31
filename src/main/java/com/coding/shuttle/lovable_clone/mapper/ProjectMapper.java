package com.coding.shuttle.lovable_clone.mapper;

import com.coding.shuttle.lovable_clone.dto.member.MemberResponse;
import com.coding.shuttle.lovable_clone.dto.project.ProjectResponse;
import com.coding.shuttle.lovable_clone.dto.project.ProjectSummaryResponse;
import com.coding.shuttle.lovable_clone.entity.Project;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

      ProjectResponse toProjectResponse(Project project);

      ProjectSummaryResponse toProjectSummaryResponse(Project project);

      List<ProjectSummaryResponse> toProjectSummaryResponse(List<Project> projects);



}
