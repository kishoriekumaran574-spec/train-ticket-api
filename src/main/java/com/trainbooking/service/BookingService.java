package com.trainbooking.service;

//Most important service! Handles ticket booking logic — checks seats, assigns seat number, creates booking record.

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trainbooking.model.Booking;
import com.trainbooking.model.Passenger;
import com.trainbooking.model.Train;
import com.trainbooking.repository.BookingRepository;
import com.trainbooking.repository.PassengerRepository;
import com.trainbooking.repository.TrainRepository;

@Service
public class BookingService {

    @Autowired 
    private BookingRepository bookingRepository;
    
    @Autowired 
    private TrainRepository trainRepository;
    
    @Autowired 
    private PassengerRepository passengerRepository;

    public Booking bookTicket(Long trainId, Long passengerId, Booking bookingRequest) {
        Train train = null;
        Passenger passenger = null;
        Booking newBooking = new Booking();

        for (Train t : trainRepository.findAll()) {
            if (t.getId().equals(trainId)) {
                train = t;
                break;
            }
        }

        if (train == null) {
            throw new RuntimeException("Train not found");
        }

        if (train.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available!");
        }

        for (Passenger p : passengerRepository.findAll()) {
            if (p.getId().equals(passengerId)) {
                passenger = p;
                break;
            }
        }

        if (passenger == null) {
            throw new RuntimeException("Passenger not found");
        }

        int seatNo = train.getTotalSeats() - train.getAvailableSeats() + 1;
        train.setAvailableSeats(train.getAvailableSeats() - 1);
        trainRepository.save(train);

        newBooking.setTrain(train);
        newBooking.setPassenger(passenger);
        newBooking.setJourneyDate(bookingRequest.getJourneyDate());
        newBooking.setSeatNumber("S" + seatNo);
        newBooking.setStatus("CONFIRMED");
        newBooking.setTotalFare(train.getFare());

        return bookingRepository.save(newBooking);
    }

    public Booking cancelBooking(Long bookingId) {
        Booking booking = null;

        for (Booking b : bookingRepository.findAll()) {
            if (b.getId().equals(bookingId)) {
                booking = b;
                break;
            }
        }

        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }

        booking.setStatus("CANCELLED");
        Train train = booking.getTrain();
        train.setAvailableSeats(train.getAvailableSeats() + 1);
        trainRepository.save(train);

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByPassenger(Long passengerId) {
        return bookingRepository.findByPassengerId(passengerId);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}