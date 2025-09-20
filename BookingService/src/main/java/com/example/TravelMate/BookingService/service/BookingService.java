package com.example.TravelMate.BookingService.service;
import com.example.TravelMate.BookingService.dto.Flight;
import com.example.TravelMate.BookingService.entity.Booking;
import com.example.TravelMate.BookingService.repository.BookingRepository;
import com.example.TravelMate.BookingService.security.ServiceJwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.net.http.HttpHeaders;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {
    double amountToPaid;
    @Autowired
    private com.example.TravelMate.BookingService.repository.BookingRepository bookingRepository;


    public Booking createBooking(String userEmail, Flight flight, int seats) {
        Booking booking = new Booking();
        booking.setUserEmail(userEmail);
        booking.setFlightId(flight.getId());
        booking.setBookingTime(LocalDateTime.now());
        booking.setSeatsBooked(seats);
        booking.setTotalPrice(flight.getPrice() * seats);
        amountToPaid = flight.getPrice()*seats;
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByUser(String userEmail) {
        return bookingRepository.findByUserEmail(userEmail);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    public String doBooking(Long bookingId, BigDecimal amount) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        BigDecimal requiredAmount = BigDecimal.valueOf(booking.getTotalPrice());
        if(amount.compareTo(requiredAmount) == 0) {
            return "Successfull";
        }
        return "Failed";

    }

}

