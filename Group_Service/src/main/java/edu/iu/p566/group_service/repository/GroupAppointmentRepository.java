package edu.iu.p566.group_service.repository;

import edu.iu.p566.group_service.model.GroupAppointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface GroupAppointmentRepository extends JpaRepository<GroupAppointment, Long> {
    List<GroupAppointment> findByInstructorId(Long instructorId);
}