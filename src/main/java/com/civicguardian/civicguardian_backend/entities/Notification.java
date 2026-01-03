package com.civicguardian.civicguardian_backend.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;
    private String type;
    private String recipient;
    private boolean readStatus;
    private String timestamp;

    // ✅ Default constructor
    public Notification() {
    }

    // ✅ Parameterized constructor
    public Notification(String message, String type, String recipient, boolean readStatus, String timestamp) {
        this.message = message;
        this.type = type;
        this.recipient = recipient;
        this.readStatus = readStatus;
        this.timestamp = timestamp;
    }

    // ✅ Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public boolean isReadStatus() {
        return readStatus;
    }

    public void setReadStatus(boolean readStatus) {
        this.readStatus = readStatus;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    // ✅ Optional toString() for logging/debugging
    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", message='" + message + '\'' +
                ", type='" + type + '\'' +
                ", recipient='" + recipient + '\'' +
                ", readStatus=" + readStatus +
                ", timestamp='" + timestamp + '\'' +
                '}';
    }
}
