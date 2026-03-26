package edu.iu.p566.appointment_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.iu.p566.appointment_service.IndividualAppointmentService;
import edu.iu.p566.appointment_service.dto.AppointmentDetailsResponse;
import edu.iu.p566.appointment_service.dto.CreateAppointmentRequest;
import edu.iu.p566.appointment_service.model.IndividualAppointment;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/appointments")
@RequiredArgsConstructor
public class IndividualAppointmentController {

    private final IndividualAppointmentService appointmentService;

    @PostMapping("/individual")
    public IndividualAppointment create(@RequestBody CreateAppointmentRequest request) {
        return appointmentService.createAppointment(request);
    }

    @GetMapping("/individual")
    public List<IndividualAppointment> getAll() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/individual/{id}/student")
    public AppointmentDetailsResponse getBookedStudent(@PathVariable Integer id) {
        return appointmentService.getBookedStudent(id);
    }
    @GetMapping("/individual/instructor/{instructorId}")
    public List<IndividualAppointment> getByInstructor(@PathVariable Integer instructorId) {
        return appointmentService.getAppointmentsByInstructor(instructorId);
    }

    @PutMapping("/individual/{id}")
    public IndividualAppointment updateAppointment(@PathVariable Integer id, @RequestBody UpdateStatusRequest request) {
        return appointmentService.updateAppointmentStatus(id, request.getStatus());
    }

    @DeleteMapping("/individual/{id}")
    public org.springframework.http.ResponseEntity<Void> deleteAppointment(
            @PathVariable Integer id,
            @org.springframework.web.bind.annotation.RequestParam(required = false) Integer instructorId) {

        if (instructorId != null) {
            appointmentService.deleteAppointmentByInstructor(id, instructorId);
        } else {
            appointmentService.deleteAppointmentById(id);
        }

        return org.springframework.http.ResponseEntity.noContent().build();
    }

    public static class UpdateStatusRequest {
        public String status;

        public UpdateStatusRequest() {}
        public UpdateStatusRequest(String status) {
            this.status = status;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    @GetMapping("/individual/{id}")
    public IndividualAppointment getById(@PathVariable Integer id) {
        return appointmentService.getById(id);
    }
    
}
