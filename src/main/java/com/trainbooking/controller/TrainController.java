package com.trainbooking.controller;

import com.trainbooking.model.Train;
import com.trainbooking.service.TrainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trains")
public class TrainController {

    @Autowired
    private TrainService trainService;

    @PostMapping
    public Train addTrain(@RequestBody Train train) {
        return trainService.addTrain(train);
    }

    @GetMapping
    public List<Train> getAllTrains() {
        return trainService.getAllTrains();
    }

    @GetMapping("/{id}")
    public Train getById(@PathVariable Long id) {
        return trainService.getTrainById(id);
    }

    @GetMapping("/search")
    public List<Train> search(@RequestParam String source, @RequestParam String destination) {
        return trainService.searchTrains(source, destination);
    }

    @PutMapping("/{id}")
    public Train update(@PathVariable Long id, @RequestBody Train train) {
        return trainService.updateTrain(id, train);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        trainService.deleteTrain(id);
        return "Train deleted successfully";
    }
}