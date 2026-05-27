package org.example.authservice.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    // Secret key
    private final SecretKey key = Keys.hmacShaKeyFor(
            "this-is-a-secret-key-for-school-project-123456".getBytes()
    );

    public String generateToken(String username) {

        return Jwts.builder()

                // user
                .subject(username)

                // created now
                .issuedAt(new Date())

                // expires in 1 hour
                .expiration(new Date(System.currentTimeMillis() + 3600000))

                // sign token
                .signWith(key)

                .compact();
    }
}
