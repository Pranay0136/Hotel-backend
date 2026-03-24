package com.example.hotelbackend.service;

import com.example.hotelbackend.entity.Booking;
import com.example.hotelbackend.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private EmailService emailService;
    // 🔒 LOCK ROOM
    public String lockRoom(String hotelName, String userEmail) {

        List<Booking> locked = bookingRepository
                .findByHotelNameAndStatus(hotelName, "LOCKED");

        // remove expired locks (15 min)
        for (Booking b : locked) {
            if (b.getLockTime().plusMinutes(15).isBefore(LocalDateTime.now())) {
                b.setStatus("EXPIRED");
                bookingRepository.save(b);
            } else {
                return "Room already locked by another user";
            }
        }

        Booking booking = new Booking();
        booking.setHotelName(hotelName);
        booking.setUserEmail(userEmail);
        booking.setStatus("LOCKED");
        booking.setLockTime(LocalDateTime.now());

        bookingRepository.save(booking);

        return "Room locked successfully";
    }

    // ✅ CONFIRM PAYMENT
    public String confirmBooking(String hotelName, String userEmail) {

        List<Booking> bookings = bookingRepository
                .findByHotelNameAndStatus(hotelName, "LOCKED");

        for (Booking b : bookings) {

            if (b.getUserEmail().equals(userEmail)) {

                // check time
                if (b.getLockTime().plusMinutes(15).isBefore(LocalDateTime.now())) {
                    b.setStatus("EXPIRED");
                    bookingRepository.save(b);
                    return "Time expired";
                }

                b.setStatus("CONFIRMED");
                bookingRepository.save(b);
                emailService.sendMail(
                        userEmail,
                        "Booking Confirmed ✅",
                        "Your booking is confirmed for " + hotelName + "\nBooking ID: " + System.currentTimeMillis()
                );
                return "Booking Confirmed";
            }
        }

        return "No active booking found";
    }

    // ❌ CANCEL / TIMEOUT
    public void expireOldBookings() {

        List<Booking> all = bookingRepository.findAll();

        for (Booking b : all) {
            if (b.getStatus().equals("LOCKED") &&
                    b.getLockTime().plusMinutes(15).isBefore(LocalDateTime.now())) {

                b.setStatus("EXPIRED");
                bookingRepository.save(b);
                emailService.sendMail(
                        b.getUserEmail(),
                        "Room Available Again 🔥",
                        "Room is now available for " + b.getHotelName()
                );
            }
        }
    }
}