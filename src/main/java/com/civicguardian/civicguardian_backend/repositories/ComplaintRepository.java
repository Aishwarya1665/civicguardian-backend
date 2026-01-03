package com.civicguardian.civicguardian_backend.repositories;

import com.civicguardian.civicguardian_backend.entities.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByEmail(String email);
}