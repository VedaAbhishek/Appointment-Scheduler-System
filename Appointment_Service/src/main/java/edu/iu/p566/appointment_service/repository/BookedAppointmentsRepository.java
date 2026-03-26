package edu.iu.p566.appointment_service.repository;

import edu.iu.p566.appointment_service.model.BookedAppointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookedAppointmentsRepository extends JpaRepository<BookedAppointment, Integer> {

    List<BookedAppointment> findByIndividualAppointmentId(Integer appointmentId);
}
