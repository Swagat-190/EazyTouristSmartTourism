package com.example.TravelMate.BookingService.controller;
import com.example.TravelMate.BookingService.dto.Flight;
import com.example.TravelMate.BookingService.entity.Booking;
import com.example.TravelMate.BookingService.flightClient.FlightServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private com.example.TravelMate.BookingService.service.BookingService bookingService;

    @Autowired
    private FlightServiceClient flightServiceClient;

    // Create booking
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public Booking createBooking(@RequestParam Long flightId,
                                 @RequestParam int seats,
                                 @RequestHeader("Authorization") String authHeader) {
        String jwtToken = authHeader.substring(7); // remove Bearer
        Flight flight = flightServiceClient.getFlightById(flightId, jwtToken);
        String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        if (flight.getAvailableSeats() < seats) {
            throw new RuntimeException("Seat is not avaliable");
        }
        Booking booking = bookingService.createBooking(userEmail, flight, seats);

        return booking;
    }

    // Get bookings for current user
    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public List<Booking> getMyBookings() {
        String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        return bookingService.getBookingsByUser(userEmail);
    }

    // Admin: get all bookings
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }
    @PostMapping("/doBooking/{bookingId}/{amount}")
    public String doBooking(@PathVariable Long bookingId , @PathVariable BigDecimal amount){
        return bookingService.doBooking(bookingId,amount);
    }

}
