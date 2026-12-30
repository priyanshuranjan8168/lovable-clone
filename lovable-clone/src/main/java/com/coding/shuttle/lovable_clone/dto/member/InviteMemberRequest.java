package com.coding.shuttle.lovable_clone.dto.member;

import com.coding.shuttle.lovable_clone.enums.ProjectRole;

public record InviteMemberRequest(
      String email,
      ProjectRole role
) {
}
