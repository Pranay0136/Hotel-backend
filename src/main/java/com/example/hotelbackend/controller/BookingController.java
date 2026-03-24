package com.example.hotelbackend.controller;

import com.example.hotelbackend.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // LOCK
    @PostMapping("/lock")
    public String lockRoom(@RequestParam String hotelName,
                           @RequestParam String userEmail) {
        return bookingService.lockRoom(hotelName, userEmail);
    }

    // CONFIRM
    @PostMapping("/confirm")
    public String confirm(@RequestParam String hotelName,
                          @RequestParam String userEmail) {
        return bookingService.confirmBooking(hotelName, userEmail);
    }
}