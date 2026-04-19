package com.trainbooking.model;

import jakarta.persistence.*;
import java.time.LocalDate;
//Booking connects Train + Passenger together. Like a ticket
@Entity // Creates "booking" table in DB
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
 // One train can have MANY bookings
 // But each booking belongs to only ONE train
 // So from Booking's perspective = @ManyToOne

    @ManyToOne// Many bookings can have ONE train
    private Train train; // links to Train table (train_id column)

    @ManyToOne // Many bookings can have ONE passenger
    private Passenger passenger;// links to Passenger table

    private LocalDate journeyDate;
    private String seatNumber;
    private String status;
    private double totalFare;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Train getTrain() { return train; }
    public void setTrain(Train train) { this.train = train; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public LocalDate getJourneyDate() { return journeyDate; }
    public void setJourneyDate(LocalDate journeyDate) { this.journeyDate = journeyDate; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getTotalFare() { return totalFare; }
    public void setTotalFare(double totalFare) { this.totalFare = totalFare; }
}