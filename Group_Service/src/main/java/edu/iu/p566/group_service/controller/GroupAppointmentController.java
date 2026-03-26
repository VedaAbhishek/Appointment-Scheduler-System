package edu.iu.p566.group_service.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.iu.p566.group_service.model.GroupAppointment;
import edu.iu.p566.group_service.services.GroupAppointmentService;

@RestController
@RequestMapping("/api/groupappointments")
public class GroupAppointmentController {

    private final GroupAppointmentService appointmentService;

    @Autowired
    public GroupAppointmentController(GroupAppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/{appointmentId}")
    public ResponseEntity<GroupAppointment> getAppointmentById(@PathVariable Long appointmentId) {
        try {
            GroupAppointment appt = appointmentService.getAppointment(appointmentId);
            return ResponseEntity.ok(appt);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/by-instructor/{instructorId}")
    public ResponseEntity<List<GroupAppointment>> getAppointmentsByInstructor(@PathVariable Long instructorId) {
        List<GroupAppointment> appts = appointmentService.getAppointmentsByInstructor(instructorId);
        return ResponseEntity.ok(appts);
    }

    @PostMapping
    public ResponseEntity<GroupAppointment> createAppointment(@RequestBody GroupAppointment appt) {
        GroupAppointment saved = appointmentService.createAppointment(appt);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{appointmentId}")
    public ResponseEntity<GroupAppointment> updateAppointment(@PathVariable Long appointmentId,
                                                              @RequestBody GroupAppointment appt) {
        try {
            GroupAppointment updated = appointmentService.updateAppointment(appointmentId, appt);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{appointmentId}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long appointmentId) {
        try {
            appointmentService.deleteAppointment(appointmentId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}