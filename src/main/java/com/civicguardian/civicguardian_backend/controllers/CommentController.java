package com.civicguardian.civicguardian_backend.controllers;

import com.civicguardian.civicguardian_backend.entities.Comment;
import com.civicguardian.civicguardian_backend.services.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;
    public CommentController(CommentService commentService) { this.commentService = commentService; }

    @PostMapping("/{incidentId}")
    public ResponseEntity<Comment> addComment(
            @PathVariable Long incidentId,
            @RequestBody Comment commentRequest,
            @AuthenticationPrincipal UserDetails userDetails) {
        Comment comment = commentService.addComment(incidentId, commentRequest.getContent(), userDetails.getUsername());
        return ResponseEntity.ok(comment);
    }

    @GetMapping("/{incidentId}")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long incidentId) {
        return ResponseEntity.ok(commentService.getCommentsByIncident(incidentId));
    }

    @PostMapping("/add")
    public Comment addComment(@RequestParam Long incidentId,
                              @RequestParam String email,
                              @RequestParam String content) {
        return commentService.addComment(incidentId, email, content);
    }

}
