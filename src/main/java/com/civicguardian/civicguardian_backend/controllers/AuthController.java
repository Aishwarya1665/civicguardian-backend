package com.civicguardian.civicguardian_backend.controllers;

import com.civicguardian.civicguardian_backend.entities.User;
import com.civicguardian.civicguardian_backend.models.AuthRequest;
import com.civicguardian.civicguardian_backend.models.AuthResponse;
import com.civicguardian.civicguardian_backend.repositories.UserRepository;
import com.civicguardian.civicguardian_backend.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil; // ✅ Fix — add @Autowired here

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // 🟢 Register a new user
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            return ResponseEntity.badRequest().body(new AuthResponse("Email already exists!", null));
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok(new AuthResponse("User registered successfully!", null));
    }

    // 🟢 Login existing user
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody AuthRequest request) {
        Optional<User> user = userRepository.findByEmail(request.getEmail());
        if (user.isEmpty()) {
            return ResponseEntity.badRequest().body(new AuthResponse("User not found!", null));
        }

        User foundUser = user.get();
        if (!passwordEncoder.matches(request.getPassword(), foundUser.getPassword())) {
            return ResponseEntity.badRequest().body(new AuthResponse("Invalid credentials!", null));
        }

        // ✅ Generate JWT Token
        String token = jwtUtil.generateToken(foundUser.getEmail());

        return ResponseEntity.ok(new AuthResponse("Login successful!", token));
    }
}
