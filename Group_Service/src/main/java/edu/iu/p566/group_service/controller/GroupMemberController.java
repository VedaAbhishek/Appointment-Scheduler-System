package edu.iu.p566.group_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.iu.p566.group_service.model.GroupMember;
import edu.iu.p566.group_service.services.GroupMemberService;

@RestController
@RequestMapping("/api/groupmembers")
public class GroupMemberController {

    @Autowired
    private GroupMemberService groupMemberService;

    @GetMapping("/getgroupmembers")
    public ResponseEntity<List<GroupMember>> getAllGroupMembers() {
        List<GroupMember> groupMembers = groupMemberService.getAllGroupMembers();
        System.out.println("Found group members: " + groupMembers.size());
        return ResponseEntity.ok(groupMembers);
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<GroupMember> getGroupMemberById(@PathVariable Long memberId) {
        try {
            GroupMember groupMember = groupMemberService.getGroupMemberById(memberId);
            return ResponseEntity.ok(groupMember);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<GroupMember>> getMembersByGroupId(@PathVariable Long groupId) {
        List<GroupMember> members = groupMemberService.getMembersByGroupId(groupId);
        return ResponseEntity.ok(members);
    }


    @GetMapping("/group/{groupId}/user/{userId}/exists")
    public ResponseEntity<Boolean> isUserInGroup(
            @PathVariable Long groupId,
            @PathVariable Long userId) {
        return ResponseEntity.ok(groupMemberService.isUserInGroup(groupId, userId));
    }


    @PostMapping
    public ResponseEntity<GroupMember> createGroupMember(@RequestBody GroupMember groupMember) {
        GroupMember saved = groupMemberService.createGroupMember(groupMember);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> deleteGroupMember(@PathVariable Long memberId) {
        groupMemberService.deleteGroupMember(memberId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/group/{groupId}")
    public ResponseEntity<Void> deleteAllMembersByGroupId(@PathVariable Long groupId) {
        groupMemberService.deleteAllMembersByGroupId(groupId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/group/{groupId}/user/{userId}")
    public ResponseEntity<Void> removeMemberFromGroup(
            @PathVariable Long groupId,
            @PathVariable Long userId) {
        groupMemberService.removeMemberFromGroup(groupId, userId);
        return ResponseEntity.noContent().build();
    }
}