package edu.iu.p566.notification_service.dto;

import lombok.Data;

@Data
public class GroupBookingNotification {
    private Long groupId;
    private Long groupAppointmentId;

    private String appointmentDate;
    private String startTime;
    private String endTime;
}
