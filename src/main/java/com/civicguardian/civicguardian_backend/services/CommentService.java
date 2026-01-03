package com.civicguardian.civicguardian_backend.services;

import com.civicguardian.civicguardian_backend.entities.Comment;
import com.civicguardian.civicguardian_backend.entities.Incident;
import com.civicguardian.civicguardian_backend.entities.User;
import com.civicguardian.civicguardian_backend.repositories.CommentRepository;
import com.civicguardian.civicguardian_backend.repositories.IncidentRepository;
import com.civicguardian.civicguardian_backend.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final IncidentRepository incidentRepository;
    private final UserRepository userRepository;

    public CommentService(CommentRepository commentRepository,
                          IncidentRepository incidentRepository,
                          UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.incidentRepository = incidentRepository;
        this.userRepository = userRepository;
    }

    public Comment addComment(Long incidentId, String email, String content) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = new Comment();
        comment.setIncident(incident);
        comment.setUser(user);
        comment.setContent(content);
        return commentRepository.save(comment);
    }


    public List<Comment> getCommentsByIncident(Long incidentId) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
        return commentRepository.findByIncident(incident);
    }
}
