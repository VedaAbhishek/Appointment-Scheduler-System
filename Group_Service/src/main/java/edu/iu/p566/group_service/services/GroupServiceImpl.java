package edu.iu.p566.group_service.services;

import java.util.List;

import edu.iu.p566.group_service.model.Groups;
import org.springframework.stereotype.Service;

import edu.iu.p566.group_service.model.GroupAppointment;
import edu.iu.p566.group_service.repository.GroupRepository;

import javax.swing.*;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;

    public GroupServiceImpl(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public Groups createGroup(Groups group) {
        return groupRepository.save(group);
    }

    @Override
    public Groups getGroupById(Long groupId) {
        return groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found with id: " + groupId));
    }

    @Override
    public List<Groups> getAllGroups() {
        return groupRepository.findAll();
    }

    @Override
    public List<Groups> getGroupsByInstructor(Long instructorId) {
        // simple pass-through to repository method
        return groupRepository.findByInstructorId(instructorId);
    }

    @Override
    public Groups deleteGroup(Long groupId) {
        Groups group = getGroupById(groupId);
        if (!groupRepository.existsById(groupId)) {
            throw new RuntimeException("Group not found with id: " + groupId);
        }
        groupRepository.deleteById(groupId);
        return group;
    }
}