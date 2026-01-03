package com.civicguardian.civicguardian_backend.services;

import com.civicguardian.civicguardian_backend.entities.Notification;
import com.civicguardian.civicguardian_backend.repositories.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    /**
     * Creates and saves a new notification
     */
    public Notification createNotification(String message, String type, String recipient) {
        Notification notification = new Notification();
        notification.setMessage(message);
        notification.setType(type);
        notification.setRecipient(recipient);
        notification.setReadStatus(false);

        // Add timestamp in readable format
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        notification.setTimestamp(timestamp);

        return notificationRepository.save(notification);
    }

    /**
     * Returns all notifications
     */
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    /**
     * Returns all notifications for a specific recipient (user/health worker/admin)
     */
    public List<Notification> getNotificationsByRecipient(String recipient) {
        return notificationRepository.findByRecipient(recipient);
    }

    /**
     * Marks a notification as read
     */
    public Notification markAsRead(Long id) {
        Optional<Notification> optionalNotification = notificationRepository.findById(id);
        if (optionalNotification.isPresent()) {
            Notification notification = optionalNotification.get();
            notification.setReadStatus(true);
            return notificationRepository.save(notification);
        }
        return null;
    }

    /**
     * Deletes a notification by ID
     */
    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
