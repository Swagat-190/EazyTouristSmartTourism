package com.example.TravelMate.FlightService.flightService;

import com.example.TravelMate.FlightService.flightEntity.Flight;
import com.example.TravelMate.FlightService.flightRepository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    public Flight addFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    public Flight updateFlight(Flight flight) {
        Flight existing = flightRepository.findById(flight.getId())
                .orElseThrow(() -> new RuntimeException("Flight not found"));
        existing.setFlightNumber(flight.getFlightNumber());
        existing.setOrigin(flight.getOrigin());
        existing.setDestination(flight.getDestination());
        existing.setDepartureTime(flight.getDepartureTime());
        existing.setArrivalTime(flight.getArrivalTime());
        existing.setPrice(flight.getPrice());
        existing.setAvailable(flight.isAvailable());
        existing.setAvailableSeats(flight.getAvailableSeats());
        return flightRepository.save(existing);
    }

    public Flight updateSeats(Long id, int seats) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
        flight.setAvailableSeats(seats);
        return flightRepository.save(flight);
    }

    public String deleteFlight(Long id) {
        flightRepository.deleteById(id);
        return "Flight deleted successfully";
    }

    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public List<Flight> searchFlights(String origin, String destination) {
        return flightRepository.findByOriginAndDestination(origin, destination);
    }
}
