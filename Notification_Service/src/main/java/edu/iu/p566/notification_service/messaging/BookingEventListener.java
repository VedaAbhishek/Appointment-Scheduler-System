package edu.iu.p566.notification_service.messaging;

import edu.iu.p566.notification_service.model.BookingCreatedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class BookingEventListener {

    @RabbitListener(queues = "notification.queue")
    public void handleBookingCreated(BookingCreatedEvent event) {
        try {
            System.out.println("Received booking.created event: " + event.correlationId);
            var p = event.payload;
            // Simple logic: log and simulate email send
            System.out.println("BookingId: " + p.bookingId + " studentId: " + p.studentId + " type: " + p.bookingType);

            // TODO: implement real email sending (JavaMailSender) or call NotificationService
            // For now we simply log and persist audit if necessary.
        } catch (Exception ex) {
            // Let it bubble to trigger requeue / DLQ depending on config
            throw new RuntimeException(ex);
        }
    }
}
