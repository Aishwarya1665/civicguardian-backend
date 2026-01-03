package com.civicguardian.civicguardian_backend.services;

import com.civicguardian.civicguardian_backend.entities.Incident;
import com.civicguardian.civicguardian_backend.entities.User;
import com.civicguardian.civicguardian_backend.repositories.IncidentRepository;
import com.civicguardian.civicguardian_backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IncidentService {

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private UserRepository userRepository;

    // Create a new incident
    public Incident reportIncident(String email, Incident incident) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isEmpty()) {
            throw new RuntimeException("User not found with email: " + email);
        }

        incident.setReportedBy(user.get());
        return incidentRepository.save(incident);
    }

    // Get all incidents reported by a user
    public List<Incident> getUserIncidents(String email) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isEmpty()) {
            throw new RuntimeException("User not found with email: " + email);
        }

        return incidentRepository.findByReportedBy(user.get());
    }

    // Get all incidents (admin or dashboard view)
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    // Update incident status
    public Incident updateIncidentStatus(Long id, String status) {
        Optional<Incident> incidentOpt = incidentRepository.findById(id);
        if (incidentOpt.isEmpty()) {
            throw new RuntimeException("Incident not found with id: " + id);
        }

        Incident incident = incidentOpt.get();
        incident.setStatus(status);
        return incidentRepository.save(incident);
    }
}
