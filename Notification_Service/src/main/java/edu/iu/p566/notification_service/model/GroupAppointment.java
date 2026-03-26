package edu.iu.p566.notification_service.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "group_appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupAppointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "instructor_id", nullable = false)
    private Long instructorId;

    @Column(name = "max_limit", nullable = false)
    private Integer maxLimit;

    @Column(name = "is_booked")
    private Boolean isBooked;

    @Column(name = "appointment_date", nullable = false)
    private LocalDate appointmentDate;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;
}
