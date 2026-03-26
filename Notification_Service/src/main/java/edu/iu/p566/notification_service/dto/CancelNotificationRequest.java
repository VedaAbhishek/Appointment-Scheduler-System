package edu.iu.p566.notification_service.dto;

import lombok.Data;

@Data
public class CancelNotificationRequest {

    private Long bookingId;
    private String bookingType; // "individual" OR "group"

    private Long studentId;              // for individual
    private Long individualAppointmentId;

    private Long groupId;                // for group
    private Long groupAppointmentId;

    private String reason;
    private String cancelledAt; // datetime as string
}
