package com.example.hotelbackend.controller;

import com.example.hotelbackend.entity.User;
import com.example.hotelbackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserService userService;

    // ✅ SIGNUP
    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        return userService.signup(user);
    }

    // ✅ SIGNIN
    @PostMapping("/signin")
    public String signin(@RequestBody User user) {
        return userService.login(user.getEmail(), user.getPassword());
    }
}