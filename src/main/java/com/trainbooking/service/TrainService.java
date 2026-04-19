package com.trainbooking.service;

//Contains all business rules for trains. Controller calls Service, Service calls Repository.

import com.trainbooking.model.Train;
import com.trainbooking.repository.TrainRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrainService {

    @Autowired // Spring automatically injects TrainRepository
    private TrainRepository trainRepository;

 // Add new train to DB
    public Train addTrain(Train train) {
        return trainRepository.save(train);
    }

 // Get all trains from DB
    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }

    // Get one train by ID
    public Train getTrainById(Long id) {
        return trainRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Train not found"));
    }

 // Search trains by source and destination
    public List<Train> searchTrains(String source, String destination) {
        return trainRepository.findBySourceAndDestination(source, destination);
    }

    public Train updateTrain(Long id, Train updated) {
        Train train = getTrainById(id);
        train.setTrainName(updated.getTrainName());
        train.setAvailableSeats(updated.getAvailableSeats());
        train.setFare(updated.getFare());
        return trainRepository.save(train);
    }

    public void deleteTrain(Long id) {
        trainRepository.deleteById(id);
    }
}