package com.trainbooking.repository;

// Handles all database operations for Passenger table.

import com.trainbooking.model.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
}