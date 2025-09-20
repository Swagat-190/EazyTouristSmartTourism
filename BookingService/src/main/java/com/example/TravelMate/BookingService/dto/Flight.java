package com.example.TravelMate.BookingService.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Flight {
    private Long id;
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private boolean available;
    private int availableSeats;


    // getters and setters
}

