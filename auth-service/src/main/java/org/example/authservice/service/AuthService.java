package org.example.authservice.service;

import org.example.authservice.model.LoginRequest;
import org.example.authservice.model.LoginResponse;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final JwtService jwtService;

    public AuthService(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        // fake login check
        if (!request.username().equals("johan") ||
                !request.password().equals("1234")) {

            throw new RuntimeException("Invalid credentials");
        }

        // create token
        String token = jwtService.generateToken(request.username());

        return new LoginResponse(token);
    }
}
