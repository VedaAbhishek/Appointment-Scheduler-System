package edu.iu.p566.notification_service.repository;

import edu.iu.p566.notification_service.model.GroupAppointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupAppointmentRepository extends JpaRepository<GroupAppointment, Long> {
}
