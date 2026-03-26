package edu.iu.p566.notification_service.dto;

import lombok.Data;

@Data
public class IndividualBookingNotification {
    private Long studentId;
    private Long appointmentId;

    private String appointmentDate;  // "2025-12-10"
    private String startTime;        // "10:00 AM"
    private String endTime;          // "10:30 AM"
}
