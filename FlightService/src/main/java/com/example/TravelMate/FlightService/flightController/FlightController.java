package com.example.TravelMate.FlightService.flightController;

import com.example.TravelMate.FlightService.flightEntity.Flight;
import com.example.TravelMate.FlightService.flightService.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    // Only AIRLINE can add flights
    @PostMapping
    public Flight addFlight(@RequestBody Flight flight) {
        return flightService.addFlight(flight);
    }

    // USER and AIRLINE can view flights
    @GetMapping
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }

    @GetMapping("/{id}")
    public Flight getFlightById(@PathVariable Long id) {
        return flightService.getFlightById(id);
    }

    @GetMapping("/search")
    public List<Flight> searchFlights(@RequestParam String source, @RequestParam String destination) {
        return flightService.searchFlights(source, destination);
    }

    // Only AIRLINE can update or delete flights
    @PutMapping("/{id}")
    public Flight updateFlight(@PathVariable Long id, @RequestBody Flight flight) {
        flight.setId(id);
        return flightService.updateFlight(flight);
    }

    @DeleteMapping("/{id}")
    public String deleteFlight(@PathVariable Long id) {
        return flightService.deleteFlight(id);
    }

    // Only AIRLINE can update seats
    @PatchMapping("/{id}/seats")
    @PreAuthorize("hasRole('AIRLINE')")
    public Flight updateSeats(@PathVariable Long id, @RequestParam int seats) {
        return flightService.updateSeats(id, seats);
    }
}
