package edu.iu.p566.group_service.services;

import java.util.List;

import edu.iu.p566.group_service.model.GroupMember;

public interface GroupMemberService {

    GroupMember createGroupMember(GroupMember groupMember);
    GroupMember getGroupMemberById(Long memberId);
    List<GroupMember> getAllGroupMembers();
    void deleteGroupMember(Long memberId);
    List<GroupMember> getMembersByGroupId(Long groupId);
    void deleteAllMembersByGroupId(Long groupId);
    boolean isUserInGroup(Long groupId, Long userId);
    void removeMemberFromGroup(Long groupId, Long userId);
}