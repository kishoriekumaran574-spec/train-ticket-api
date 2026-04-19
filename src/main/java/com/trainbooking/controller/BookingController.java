package com.trainbooking.controller;

import com.trainbooking.model.Booking;
import com.trainbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/book/{trainId}/{passengerId}")
    public Booking book(@PathVariable Long trainId,
                        @PathVariable Long passengerId,
                        @RequestBody Booking booking) {
        return bookingService.bookTicket(trainId, passengerId, booking);
    }

    @PutMapping("/cancel/{bookingId}")
    public Booking cancel(@PathVariable Long bookingId) {
        return bookingService.cancelBooking(bookingId);
    }

    @GetMapping("/passenger/{passengerId}")
    public List<Booking> getByPassenger(@PathVariable Long passengerId) {
        return bookingService.getBookingsByPassenger(passengerId);
    }

    @GetMapping
    public List<Booking> getAll() {
        return bookingService.getAllBookings();
    }
}