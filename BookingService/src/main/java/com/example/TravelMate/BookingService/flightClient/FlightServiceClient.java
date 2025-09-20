package com.example.TravelMate.BookingService.flightClient;
import com.example.TravelMate.BookingService.dto.Flight;
import com.example.TravelMate.BookingService.security.ServiceJwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class FlightServiceClient {

    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private ServiceJwtUtil serviceJwtUtil;

    private final String FLIGHT_SERVICE_URL = "http://localhost:8081/flights"; // Flight Service URL

    public Flight getFlightById(Long flightId, String jwtToken) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + jwtToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Flight> response =
                restTemplate.exchange(FLIGHT_SERVICE_URL + "/" + flightId, HttpMethod.GET, entity, Flight.class);

        return response.getBody();
    }


}


