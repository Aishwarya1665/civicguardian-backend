package com.civicguardian.civicguardian_backend.controllers;

import org.springframework.web.bind.annotation.*;
import com.civicguardian.civicguardian_backend.services.FeedbackService;
import com.civicguardian.civicguardian_backend.entities.Feedback;
import com.civicguardian.civicguardian_backend.entities.User;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping("/submit")
    public Feedback submitFeedback(@RequestParam String category,
                                   @RequestParam String message,
                                   @RequestParam Long userId) {
        // TODO: Fetch the User entity from UserRepository using userId
        User user = new User(); // replace with real fetch
        user.setId(userId);     // set the id temporarily
        return feedbackService.submitFeedback(category, message, user);
    }

    @GetMapping("/all")
    public List<Feedback> getAllFeedbacks() {
        return feedbackService.getAllFeedbacks();
    }
}
