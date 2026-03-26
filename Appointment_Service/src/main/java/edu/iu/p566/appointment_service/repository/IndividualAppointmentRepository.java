package edu.iu.p566.appointment_service.repository;

import edu.iu.p566.appointment_service.model.IndividualAppointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IndividualAppointmentRepository extends JpaRepository<IndividualAppointment, Integer> {

    List<IndividualAppointment> findByInstructorId(Integer instructorId);

    List<IndividualAppointment> findByAppointmentDate(LocalDate appointmentDate);
}
