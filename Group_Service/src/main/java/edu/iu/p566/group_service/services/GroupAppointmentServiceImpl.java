package edu.iu.p566.group_service.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.iu.p566.group_service.model.GroupAppointment;
import edu.iu.p566.group_service.repository.GroupAppointmentRepository;

@Service
public class GroupAppointmentServiceImpl implements GroupAppointmentService {

    private final GroupAppointmentRepository groupAppointmentRepository;

    public GroupAppointmentServiceImpl(GroupAppointmentRepository groupAppointmentRepository) {
        this.groupAppointmentRepository = groupAppointmentRepository;
    }

    @Override
    public GroupAppointment createAppointment(GroupAppointment appt) {
        return groupAppointmentRepository.save(appt);
    }

    @Override
    public GroupAppointment getAppointment(Long id) {
        return groupAppointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Group Appointment not found with id: " + id));
    }

    @Override
    public List<GroupAppointment> getAppointmentsByInstructor(Long instructorId) {
        return groupAppointmentRepository.findByInstructorId(instructorId);
    }

    @Override
    @Transactional
    public GroupAppointment updateAppointment(Long id, GroupAppointment updated) {
        GroupAppointment existing = groupAppointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Group Appointment not found with id: " + id));

        if (updated.getAppointmentDate() != null) {
            existing.setAppointmentDate(updated.getAppointmentDate());
        }
        if (updated.getStartTime() != null) {
            existing.setStartTime(updated.getStartTime());
        }
        if (updated.getEndTime() != null) {
            existing.setEndTime(updated.getEndTime());
        }
        if (updated.getDescription() != null) {
            existing.setDescription(updated.getDescription());
        }
        if (updated.getInstructorId() != null) {
            existing.setInstructorId(updated.getInstructorId());
        }
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus());
        }

        return groupAppointmentRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteAppointment(Long id) {
        if (!groupAppointmentRepository.existsById(id)) {
            throw new RuntimeException("Group Appointment not found with id: " + id);
        }
        groupAppointmentRepository.deleteById(id);
    }
}
