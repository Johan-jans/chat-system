package org.example.bffservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/users")
public class UserController {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${user.service.url}")
    private String userServiceUrl;

    // Forward create user to user-service
    @PostMapping
    public ResponseEntity<Object> createUser(@RequestBody Object body) {
        return restTemplate.postForEntity(
                userServiceUrl + "/users",
                body,
                Object.class
        );
    }

    // Forward get all users to user-service
    @GetMapping
    public ResponseEntity<Object> getUsers() {
        return ResponseEntity.ok(
                restTemplate.getForObject(userServiceUrl + "/users", Object.class)
        );
    }
}
