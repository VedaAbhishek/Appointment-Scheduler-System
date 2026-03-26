package edu.iu.p566.notification_service.controller;

import edu.iu.p566.notification_service.dto.GroupBookingNotification;
import edu.iu.p566.notification_service.dto.IndividualBookingNotification;
import edu.iu.p566.notification_service.dto.CancelNotificationRequest;
import edu.iu.p566.notification_service.service.NotificationService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")  // optional
public class NotificationController {

    private final NotificationService notificationService;

    // -----------------------------
    // INDIVIDUAL BOOKED
    // -----------------------------
    @PostMapping("/individual/booked")
    public ResponseEntity<Void> individualBooked(@RequestBody IndividualBookingNotification event) {
        notificationService.sendIndividualBooked(event);
        return ResponseEntity.ok().build();
    }

    // -----------------------------
    // INDIVIDUAL CANCELLED
    // -----------------------------
    @PostMapping("/individual/cancelled")
    public ResponseEntity<Void> individualCancelled(@RequestBody CancelNotificationRequest event) {
        notificationService.sendIndividualCancelled(event);
        return ResponseEntity.ok().build();
    }

    // -----------------------------
    // GROUP BOOKED
    // -----------------------------
    @PostMapping("/group/booked")
    public ResponseEntity<Void> groupBooked(@RequestBody GroupBookingNotification event) {
        notificationService.sendGroupBooked(event);
        return ResponseEntity.ok().build();
    }

    // -----------------------------
    // GROUP CANCELLED
    // -----------------------------
    @PostMapping("/group/cancelled")
    public ResponseEntity<Void> groupCancelled(@RequestBody CancelNotificationRequest event) {
        notificationService.sendGroupCancelled(event);
        return ResponseEntity.ok().build();
    }
}
