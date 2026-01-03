package com.civicguardian.civicguardian_backend.services;

import com.civicguardian.civicguardian_backend.entities.Complaint;
import com.civicguardian.civicguardian_backend.repositories.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    // ✅ Submit a new complaint
    public Complaint submitComplaint(Complaint complaint) {
        complaint.setStatus("Submitted");
        return complaintRepository.save(complaint);
    }

    // ✅ Get all complaints
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    // ✅ Get complaint by ID
    public Optional<Complaint> getComplaintById(Long id) {
        return complaintRepository.findById(id);
    }

    // ✅ Get complaints by email
    public List<Complaint> getComplaintsByEmail(String email) {
        return complaintRepository.findByEmail(email);
    }

    // ✅ Update complaint status
    public Complaint updateStatus(Long id, String status) {
        Optional<Complaint> optionalComplaint = complaintRepository.findById(id);
        if (optionalComplaint.isPresent()) {
            Complaint complaint = optionalComplaint.get();
            complaint.setStatus(status);
            return complaintRepository.save(complaint);
        } else {
            throw new RuntimeException("Complaint not found with ID: " + id);
        }
    }
}
