package edu.iu.p566.appointment_service.dto;

import lombok.*;

@Data
@AllArgsConstructor
public class AppointmentDetailsResponse {

    private Integer appointmentId;
    private String studentName;
}
