package edu.iu.p566.group_service.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.iu.p566.group_service.model.GroupMember;
import edu.iu.p566.group_service.repository.GroupMemberRepository;

@Service
public class GroupMemberServiceImpl implements GroupMemberService {

    private final GroupMemberRepository groupMemberRepository;

    public GroupMemberServiceImpl(GroupMemberRepository groupMemberRepository) {
        this.groupMemberRepository = groupMemberRepository;
    }

    // Adds the member to the group
    @Override
    public GroupMember createGroupMember(GroupMember groupMember) {
        return groupMemberRepository.save(groupMember);
    }

    @Override
    public GroupMember getGroupMemberById(Long groupMemberId) {
        return groupMemberRepository.findById(groupMemberId)
                .orElseThrow(() -> new RuntimeException("GroupMember not found with id: " + groupMemberId));
    }

    @Override
    public List<GroupMember> getAllGroupMembers() {
        return groupMemberRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteGroupMember(Long groupMemberId) {
        if (!groupMemberRepository.existsById(groupMemberId)) {
            throw new RuntimeException("GroupMember not found with id: " + groupMemberId);
        }
        groupMemberRepository.deleteById(groupMemberId);
    }

    @Override
    public List<GroupMember> getMembersByGroupId(Long groupId) {
        return groupMemberRepository.findByGroupId(groupId);
    }

    @Override
    @Transactional
    public void deleteAllMembersByGroupId(Long groupId) {
        groupMemberRepository.deleteByGroupId(groupId);
    }

    @Override
    public boolean isUserInGroup(Long groupId, Long userId) {
        return groupMemberRepository.existsByGroupIdAndUserId(groupId, userId);
    }

    @Override
    @Transactional
    public void removeMemberFromGroup(Long groupId, Long userId) {
        groupMemberRepository.deleteByGroupIdAndUserId(groupId, userId);
    }
}