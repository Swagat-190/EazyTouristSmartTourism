package com.example.TravelMate.BookingService.entity;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userEmail;
    private Long flightId;
    private LocalDateTime bookingTime;
    private int seatsBooked;
    private double totalPrice;



    // getters and setters
}

