package com.coding.shuttle.lovable_clone.Service.impl;

import com.coding.shuttle.lovable_clone.Service.ProjectMemberService;
import com.coding.shuttle.lovable_clone.dto.member.InviteMemberRequest;
import com.coding.shuttle.lovable_clone.dto.member.MemberResponse;
import com.coding.shuttle.lovable_clone.dto.member.UpdateMemberRoleRequest;
import com.coding.shuttle.lovable_clone.entity.Project;
import com.coding.shuttle.lovable_clone.mapper.ProjectMapper;
import com.coding.shuttle.lovable_clone.mapper.ProjectMemberMapper;
import com.coding.shuttle.lovable_clone.repository.ProjectMemberRepository;
import com.coding.shuttle.lovable_clone.repository.ProjectRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@FieldDefaults(makeFinal=true,level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class ProjectMemberServiceImpl implements ProjectMemberService {

    ProjectMemberRepository projectMemberRepository;
    ProjectMemberMapper projectMemberMapper;
    ProjectRepository projectRepository;
    @Override
    public List<MemberResponse> getProjectMembers(Long projectId, Long userId) {
        Project project=getAccessibleProjectById(projectId,userId);
        List<MemberResponse> memberResponseList=new ArrayList<>();
        memberResponseList.add(projectMemberMapper.toProjectMemberResponseFromOwner(project.getOwner()));
        memberResponseList.addAll(projectMemberRepository.findByIdProjectId(projectId)
                .stream()
                .map(projectMemberMapper::toProjectMemberResponseFromMember)
                .toList());
        return memberResponseList;
    }

    @Override
    public MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId) {
        return null;
    }

    @Override
    public MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId) {
        return null;
    }

    @Override
    public MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId) {
        return null;
    }

    ///Internal Functions
    public Project getAccessibleProjectById(Long projectId, Long userId) {
        return projectRepository.findAccessibleProjectById(projectId,userId).orElseThrow();
    }
}
