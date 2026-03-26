package edu.iu.p566.notification_service.service;

import edu.iu.p566.notification_service.dto.*;
import edu.iu.p566.notification_service.email.EmailSender;
import edu.iu.p566.notification_service.model.User;
import edu.iu.p566.notification_service.model.GroupMember;
import edu.iu.p566.notification_service.repository.UserRepository;
import edu.iu.p566.notification_service.repository.GroupMemberRepository;
import edu.iu.p566.notification_service.repository.IndividualAppointmentRepository;
import edu.iu.p566.notification_service.repository.GroupAppointmentRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final EmailSender emailSender;
    private final UserRepository userRepository;
    private final GroupMemberRepository groupMemberRepository;
    private final IndividualAppointmentRepository individualAppointmentRepository;
    private final GroupAppointmentRepository groupAppointmentRepository;

    // ---------------------------------------------------------
    // HELPERS
    // ---------------------------------------------------------

    private String getStudentEmail(Long studentId) {
        return userRepository.findById(studentId)
                .map(User::getEmail)
                .orElseThrow(() -> new RuntimeException("Student not found: " + studentId));
    }

    private List<String> getStudentEmailsForGroup(Long groupId) {
    List<GroupMember> members = groupMemberRepository.findByGroupId(groupId);

    return members.stream()
        .map(m -> userRepository.findById(m.getUserId())
            .map(User::getEmail)
            .orElseThrow(() -> new RuntimeException("Student not found: " + m.getUserId())))
        .map(Object::toString)
        .toList();
    }

    // ---------------------------------------------------------
    // INDIVIDUAL BOOKED
    // ---------------------------------------------------------
    public void sendIndividualBooked(IndividualBookingNotification event) {

        String studentEmail = getStudentEmail(event.getStudentId());

        String subject = "Your Appointment is Booked";
        String body = """
                Your appointment has been successfully booked.

                Date: %s
                Time: %s - %s
                """
                .formatted(event.getAppointmentDate(), event.getStartTime(), event.getEndTime());

        emailSender.send(studentEmail, subject, body);
    }

    // ---------------------------------------------------------
    // INDIVIDUAL CANCELLED
    // ---------------------------------------------------------
    public void sendIndividualCancelled(CancelNotificationRequest event) {

        String studentEmail = getStudentEmail(event.getStudentId());

        String subject = "Your Appointment Was Cancelled";
        String body = """
                Your appointment has been cancelled.

                Reason: %s
                """
                .formatted(event.getReason());

        emailSender.send(studentEmail, subject, body);
    }

    // ---------------------------------------------------------
    // GROUP BOOKED
    // ---------------------------------------------------------
    public void sendGroupBooked(GroupBookingNotification event) {

        List<String> emails = getStudentEmailsForGroup(event.getGroupId());

        String subject = "Your Group Appointment is Booked";
        String body = """
                Your group has booked an appointment.

                Date: %s
                Time: %s - %s
                """
                .formatted(event.getAppointmentDate(), event.getStartTime(), event.getEndTime());

        emails.forEach(email -> emailSender.send(email, subject, body));
    }

    // ---------------------------------------------------------
    // GROUP CANCELLED
    // ---------------------------------------------------------
    public void sendGroupCancelled(CancelNotificationRequest event) {

        List<String> emails = getStudentEmailsForGroup(event.getGroupId());

        String subject = "Group Appointment Cancelled";
        String body = """
                Your group appointment has been cancelled.

                Reason: %s
                """
                .formatted(event.getReason());

        emails.forEach(email -> emailSender.send(email, subject, body));
    }
}
