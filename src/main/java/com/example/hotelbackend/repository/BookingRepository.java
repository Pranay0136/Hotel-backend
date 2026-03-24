package com.example.hotelbackend.repository;

import com.example.hotelbackend.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByHotelNameAndStatus(String hotelName, String status);
}