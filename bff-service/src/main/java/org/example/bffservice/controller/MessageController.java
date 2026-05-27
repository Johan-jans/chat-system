package org.example.bffservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${message.service.url}")
    private String messageServiceUrl;

    // Forward send message to message-service (JWT required – checked by JwtFilter)
    @PostMapping
    public ResponseEntity<Object> sendMessage(@RequestBody Object body) {
        return restTemplate.postForEntity(
                messageServiceUrl + "/messages",
                body,
                Object.class
        );
    }

    // Forward get all messages to message-service (JWT required – checked by JwtFilter)
    @GetMapping
    public ResponseEntity<Object> getMessages() {
        return ResponseEntity.ok(
                restTemplate.getForObject(messageServiceUrl + "/messages", Object.class)
        );
    }
}
