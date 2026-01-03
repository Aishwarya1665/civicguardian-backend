package com.civicguardian.civicguardian_backend.services;

import org.springframework.stereotype.Service;
import com.civicguardian.civicguardian_backend.entities.Feedback;
import com.civicguardian.civicguardian_backend.repositories.FeedbackRepository;
import com.civicguardian.civicguardian_backend.entities.User;

import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    public Feedback submitFeedback(String category, String message, User user) {
        Feedback feedback = new Feedback();
        feedback.setCategory(category);
        feedback.setMessage(message);
        feedback.setUser(user);
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAll();
    }
}
