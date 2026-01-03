package com.civicguardian.civicguardian_backend.controllers;

import com.civicguardian.civicguardian_backend.entities.Incident;
import com.civicguardian.civicguardian_backend.services.IncidentService;
import com.civicguardian.civicguardian_backend.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
public class IncidentController {

    @Autowired
    private IncidentService incidentService;

    @Autowired
    private JwtUtil jwtUtil;

    // 🟢 Report new incident (protected route)
    @PostMapping("/report")
    public ResponseEntity<?> reportIncident(@RequestHeader("Authorization") String authHeader,
                                            @RequestBody Incident incident) {
        String token = authHeader.substring(7); // remove "Bearer "
        String email = jwtUtil.extractEmail(token);
        Incident savedIncident = incidentService.reportIncident(email, incident);
        return ResponseEntity.ok(savedIncident);
    }

    // 🟢 Get all incidents reported by logged-in user
    @GetMapping("/my")
    public ResponseEntity<?> getMyIncidents(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        String email = jwtUtil.extractEmail(token);
        List<Incident> incidents = incidentService.getUserIncidents(email);
        return ResponseEntity.ok(incidents);
    }

    // 🟢 Get all incidents (for admin/dashboard)
    @GetMapping("/all")
    public ResponseEntity<?> getAllIncidents() {
        return ResponseEntity.ok(incidentService.getAllIncidents());
    }

    // 🟢 Update status of an incident
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateIncidentStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(incidentService.updateIncidentStatus(id, status));
    }
}
