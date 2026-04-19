package com.trainbooking.controller;

import com.trainbooking.model.Passenger;
import com.trainbooking.service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    @Autowired
    private PassengerService passengerService;

    @PostMapping
    public Passenger register(@RequestBody Passenger passenger) {
        return passengerService.register(passenger);
    }

    @GetMapping
    public List<Passenger> getAll() {
        return passengerService.getAll();
    }

    @GetMapping("/{id}")
    public Passenger getById(@PathVariable Long id) {
        return passengerService.getById(id);
    }
}