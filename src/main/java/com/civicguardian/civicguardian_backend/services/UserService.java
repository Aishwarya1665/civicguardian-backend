package com.civicguardian.civicguardian_backend.services;

import com.civicguardian.civicguardian_backend.entities.User;
import com.civicguardian.civicguardian_backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register new user
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // Get all registered users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get user by email safely
    public User getUserByEmail(String email) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        return optionalUser.orElse(null); // return null if not found
    }
}
