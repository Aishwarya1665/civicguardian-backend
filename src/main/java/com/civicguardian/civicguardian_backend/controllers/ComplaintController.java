package com.civicguardian.civicguardian_backend.controllers;

import com.civicguardian.civicguardian_backend.entities.Complaint;
import com.civicguardian.civicguardian_backend.services.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "http://localhost:3000") // Allow React frontend access
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    // Submit a new complaint
    @PostMapping("/submit")
    public ResponseEntity<?> submitComplaint(@RequestBody Complaint complaint) {
        try {
            Complaint savedComplaint = complaintService.submitComplaint(complaint);
            return ResponseEntity.ok(savedComplaint);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error submitting the complaint. Please try again.");
        }
    }

    // Get all complaints
    @GetMapping
    public List<Complaint> getAllComplaints() {
        return complaintService.getAllComplaints();
    }

    // Get complaint by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getComplaintById(@PathVariable Long id) {
        Optional<Complaint> complaint = complaintService.getComplaintById(id);
        return complaint.isPresent()
                ? ResponseEntity.ok(complaint.get())
                : ResponseEntity.status(404).body("Complaint not found.");
    }

    // Get complaint by email
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getComplaintByEmail(@PathVariable String email) {
        List<Complaint> complaints = complaintService.getComplaintsByEmail(email);
        return complaints.isEmpty()
                ? ResponseEntity.status(404).body("No complaints found for this email.")
                : ResponseEntity.ok(complaints);
    }

    // Update complaint status (for admin dashboard)
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            Complaint updatedComplaint = complaintService.updateStatus(id, status);
            return ResponseEntity.ok(updatedComplaint);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error updating status.");
        }
    }
}
