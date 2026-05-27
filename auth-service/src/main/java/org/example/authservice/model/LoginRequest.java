package org.example.authservice.model;

public record LoginRequest(

        String username,
        String password
) {
}
