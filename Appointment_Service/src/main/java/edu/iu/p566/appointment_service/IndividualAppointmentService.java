package edu.iu.p566.appointment_service;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.iu.p566.appointment_service.dto.AppointmentDetailsResponse;
import edu.iu.p566.appointment_service.dto.CreateAppointmentRequest;
import edu.iu.p566.appointment_service.model.BookedAppointment;
import edu.iu.p566.appointment_service.model.IndividualAppointment;
import edu.iu.p566.appointment_service.repository.BookedAppointmentsRepository;
import edu.iu.p566.appointment_service.repository.IndividualAppointmentRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IndividualAppointmentService {

    private final IndividualAppointmentRepository appointmentRepository;
    private final BookedAppointmentsRepository bookedRepository;

    public IndividualAppointment createAppointment(CreateAppointmentRequest request) {

        IndividualAppointment appointment = IndividualAppointment.builder()
                .instructorId(request.getInstructorId())
                .appointmentDate(request.getAppointmentDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .location(request.getLocation())
                .description(request.getDescription())
                .status("available")
                .build();

        return appointmentRepository.save(appointment);
    }

    public List<IndividualAppointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public AppointmentDetailsResponse getBookedStudent(Integer appointmentId) {

        List<BookedAppointment> bookings =
                bookedRepository.findByIndividualAppointmentId(appointmentId);

        if (bookings.isEmpty()) {
            return new AppointmentDetailsResponse(appointmentId, "No student booked");
        }

        // Normally you'd call User-Service to fetch student name
        Integer studentId = bookings.get(0).getStudentId();

        return new AppointmentDetailsResponse(appointmentId, "Student ID = " + studentId);
    }

    public IndividualAppointment getById(Integer id) {
    return appointmentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }


    public List<IndividualAppointment> getAppointmentsByInstructor(Integer instructorId) {
    return appointmentRepository.findByInstructorId(instructorId);
    }

    public IndividualAppointment updateAppointmentStatus(Integer appointmentId, String status) {
        IndividualAppointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + appointmentId));

        if (status != null) {
            appointment.setStatus(status);
        }

        return appointmentRepository.save(appointment);
    }

    public void deleteAppointmentByInstructor(Integer appointmentId, Integer instructorId) {
        IndividualAppointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + appointmentId));

        if (appointment.getInstructorId() == null || !appointment.getInstructorId().equals(instructorId)) {
            throw new RuntimeException("Instructor not authorized to delete this appointment");
        }

        // Remove any existing bookings for this appointment first to keep DB consistent
        List<BookedAppointment> bookings = bookedRepository.findByIndividualAppointmentId(appointmentId);
        if (!bookings.isEmpty()) {
            bookedRepository.deleteAll(bookings);
        }

        appointmentRepository.delete(appointment);
    }

    /**
     * Delete appointment and any related bookings by appointment id without instructor authorization.
     * Useful for administrative or trusted service-to-service calls.
     */
    public void deleteAppointmentById(Integer appointmentId) {
        IndividualAppointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + appointmentId));

        List<BookedAppointment> bookings = bookedRepository.findByIndividualAppointmentId(appointmentId);
        if (!bookings.isEmpty()) {
            bookedRepository.deleteAll(bookings);
        }

        appointmentRepository.delete(appointment);
    }
}
