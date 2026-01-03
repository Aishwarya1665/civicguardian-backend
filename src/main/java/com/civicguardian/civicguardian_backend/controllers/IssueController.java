package com.civicguardian.civicguardian_backend.controllers;

import com.civicguardian.civicguardian_backend.entities.Issue;
import com.civicguardian.civicguardian_backend.entities.User;
import com.civicguardian.civicguardian_backend.repositories.IssueRepository;
import com.civicguardian.civicguardian_backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "http://localhost:3000")
public class IssueController {

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/all")
    public ResponseEntity<List<Issue>> getAllIssues() {
        return ResponseEntity.ok(issueRepository.findAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateIssueStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam Long adminId
    ) {
        Optional<User> adminOpt = userRepository.findById(adminId);
        if (adminOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Admin not found");
        }
        User admin = adminOpt.get();

        if (!"ADMIN".equalsIgnoreCase(admin.getRole().getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Only admins can update issue status");
        }

        Optional<Issue> issueOpt = issueRepository.findById(id);
        if (issueOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Issue not found");
        }

        Issue issue = issueOpt.get();
        issue.setStatus(status);
        issueRepository.save(issue);

        return ResponseEntity.ok().body("{\"message\":\"Issue status updated successfully\"}");
    }

    @GetMapping("/test")
    public String test() {
        return "IssueController working!";
    }
}
