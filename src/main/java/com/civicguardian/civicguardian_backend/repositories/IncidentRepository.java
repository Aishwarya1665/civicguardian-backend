package com.civicguardian.civicguardian_backend.repositories;

import com.civicguardian.civicguardian_backend.entities.Incident;
import com.civicguardian.civicguardian_backend.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {

    // Fetch all incidents reported by a specific user
    List<Incident> findByReportedBy(User user);

    // Fetch all incidents with a specific status
    List<Incident> findByStatus(String status);
}
