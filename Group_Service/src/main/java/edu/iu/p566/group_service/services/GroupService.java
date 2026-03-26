package edu.iu.p566.group_service.services;

import java.util.List;

import edu.iu.p566.group_service.model.Groups;
import org.springframework.data.domain.Page;

import edu.iu.p566.group_service.model.GroupAppointment;

public interface GroupService {

    Groups createGroup(Groups group);
    Groups getGroupById(Long groupId);
    List<Groups> getAllGroups();
    List<Groups> getGroupsByInstructor(Long instructorId);
    Groups deleteGroup(Long groupId);
}
