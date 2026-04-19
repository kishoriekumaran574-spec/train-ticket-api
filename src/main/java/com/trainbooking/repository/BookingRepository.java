package com.trainbooking.repository;

//Handles all database operations for Booking table.

import com.trainbooking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Custom method to find bookings by passenger

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByPassengerId(Long passengerId);
}