package com.example.TravelMate.BookingService.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ServiceJwtUtil {

    private static final String SECRET =
            "MyVeryLongJwtSecretKeyThatIsAtLeastSixtyFourCharactersLong1234567890";

    public String generateServiceToken() {
        return Jwts.builder()
                .setSubject("booking-service")
                .claim("role", "AIRLINE") // ✅ FlightService expects this
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }
}
