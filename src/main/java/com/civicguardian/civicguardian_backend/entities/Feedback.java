package com.civicguardian.civicguardian_backend.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "feedbacks")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category;

    @Column(length = 1000)
    private String message;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Feedback() {
    }

    public Feedback(String category, String message, User user) {
        this.category = category;
        this.message = message;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
