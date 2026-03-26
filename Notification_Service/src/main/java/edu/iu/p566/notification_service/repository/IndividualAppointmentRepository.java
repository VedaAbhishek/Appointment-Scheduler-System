package edu.iu.p566.notification_service.repository;

import edu.iu.p566.notification_service.model.IndividualAppointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IndividualAppointmentRepository extends JpaRepository<IndividualAppointment, Long> {
}

