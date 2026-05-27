package org.example.bffservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${auth.service.url}")
    private String authServiceUrl;

    // Forward login to auth-service
    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody Object body) {
        return restTemplate.postForEntity(
                authServiceUrl + "/auth/login",
                body,
                Object.class
        );
    }
}
