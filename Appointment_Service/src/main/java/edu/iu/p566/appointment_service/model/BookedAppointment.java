package edu.iu.p566.appointment_service.model;

import org.hibernate.annotations.Immutable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "booked_appointments")
@Immutable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookedAppointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Integer bookingId;

    @Column(name = "individual_appointment_id")
    private Integer individualAppointmentId;

    @Column(name = "student_id")
    private Integer studentId;

    @Column(name = "booking_type")
    private String bookingType;
}
