package com.civicguardian.civicguardian_backend.controllers;

import com.civicguardian.civicguardian_backend.entities.Notification;
import com.civicguardian.civicguardian_backend.services.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")  // allows frontend access — adjust origin for security if needed
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    /**
     * Create a new notification
     * Example JSON Body:
     * {
     *   "message": "Vaccine due tomorrow",
     *   "type": "Reminder",
     *   "recipient": "parent123"
     * }
     */
    @PostMapping("/create")
    public Notification createNotification(@RequestBody Notification notificationRequest) {
        return notificationService.createNotification(
                notificationRequest.getMessage(),
                notificationRequest.getType(),
                notificationRequest.getRecipient()
        );
    }

    /**
     * Get all notifications
     */
    @GetMapping("/all")
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }

    /**
     * Get all notifications for a specific recipient
     */
    @GetMapping("/user/{recipient}")
    public List<Notification> getNotificationsByRecipient(@PathVariable String recipient) {
        return notificationService.getNotificationsByRecipient(recipient);
    }

    /**
     * Mark a notification as read
     */
    @PutMapping("/read/{id}")
    public Notification markAsRead(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }

    /**
     * Delete a notification by ID
     */
    @DeleteMapping("/delete/{id}")
    public String deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return "Notification deleted successfully!";
    }
}
