package com.example.hotelbackend.service;

import com.example.hotelbackend.entity.User;
import com.example.hotelbackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ✅ SIGNUP METHOD (ADD THIS)
    public String signup(User user) {

        // check if already exists
        User existing = userRepository.findByEmail(user.getEmail());

        if (existing != null) {
            return "Email already registered";
        }

        userRepository.save(user);
        return "User registered successfully";
    }

    // ✅ LOGIN METHOD
    public String login(String email, String password) {
        User user = userRepository.findByEmail(email);

        if (user == null) {
            return "User not found";
        }

        if (!user.getPassword().equals(password)) {
            return "Invalid credentials";
        }

        return "Login successful";
    }
}