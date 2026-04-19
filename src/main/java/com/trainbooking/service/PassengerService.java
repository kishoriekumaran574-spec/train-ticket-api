package com.trainbooking.service;

//Handles passenger registration and retrieval.

import com.trainbooking.model.Passenger;
import com.trainbooking.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PassengerService {

    @Autowired
    private PassengerRepository passengerRepository;

 // Register new passenger
    public Passenger register(Passenger passenger) {
        return passengerRepository.save(passenger);
    }

 // Get passenger by ID
    public Passenger getById(Long id) {
        return passengerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Passenger not found"));
    }

    // Get all passengers
    public List<Passenger> getAll() {
        return passengerRepository.findAll();
    }
}