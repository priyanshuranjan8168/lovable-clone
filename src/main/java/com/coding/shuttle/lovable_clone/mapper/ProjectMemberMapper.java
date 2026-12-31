package com.coding.shuttle.lovable_clone.mapper;

import com.coding.shuttle.lovable_clone.dto.member.MemberResponse;
import com.coding.shuttle.lovable_clone.entity.ProjectMember;
import com.coding.shuttle.lovable_clone.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {
   MemberResponse toProjectMemberResponseFromOwner(User user);
   MemberResponse toProjectMemberResponseFromMember(ProjectMember member);
}
