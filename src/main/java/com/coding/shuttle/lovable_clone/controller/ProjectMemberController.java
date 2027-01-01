package com.coding.shuttle.lovable_clone.controller;

import com.coding.shuttle.lovable_clone.Service.ProjectMemberService;
import com.coding.shuttle.lovable_clone.dto.member.InviteMemberRequest;
import com.coding.shuttle.lovable_clone.dto.member.MemberResponse;
import com.coding.shuttle.lovable_clone.dto.member.UpdateMemberRoleRequest;
import com.coding.shuttle.lovable_clone.entity.ProjectMember;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projectId}/members")
public class ProjectMemberController {
      private final ProjectMemberService projectMemberService;//Constructor dependency injection
    //if I do the autowired then I need to remove the final then it is mutable  I want to make this immutable so we use that
    @GetMapping
    public ResponseEntity<List<MemberResponse>> getProjectMembers(@PathVariable Long projectId){
        Long userId=1L;
        return ResponseEntity.ok( projectMemberService.getProjectMembers(projectId,userId));
    }
    @PostMapping
    public ResponseEntity<MemberResponse> inviteMember(
            @PathVariable Long projectId,
            @RequestBody @Valid InviteMemberRequest request
    ){
       Long userId=1L;
       return ResponseEntity.status(HttpStatus.CREATED).body(projectMemberService.inviteMember(projectId,request,userId));
    }

    @PatchMapping("/{memberId}")
    public ResponseEntity<MemberResponse> updateMemberRole( @PathVariable Long projectId,
                                                            @PathVariable Long memberId,
                                                            @RequestBody @Valid UpdateMemberRoleRequest request){
      Long userId=1L;
      return ResponseEntity.ok(projectMemberService.updateMemberRole(projectId,memberId,request,userId));
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> deleteMember( @PathVariable Long projectId,
                                                            @PathVariable Long memberId
                                                            ){
     Long userId=1L;
    projectMemberService.deleteProjectMember(projectId,memberId,userId);
      return ResponseEntity.noContent().build();
    }




}
