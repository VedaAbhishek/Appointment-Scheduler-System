package edu.iu.p566.group_service.services;

import edu.iu.p566.group_service.model.GroupAppointment;

import java.util.List;

public interface GroupAppointmentService {

    GroupAppointment createAppointment(GroupAppointment appt);
    GroupAppointment getAppointment(Long id);
    List<GroupAppointment> getAppointmentsByInstructor(Long instructorId);
    GroupAppointment updateAppointment(Long id, GroupAppointment updated);
    void deleteAppointment(Long id);
}
