package com.example.TravelMate.BookingService.repository;
import com.example.TravelMate.BookingService.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserEmail(String email);
}

