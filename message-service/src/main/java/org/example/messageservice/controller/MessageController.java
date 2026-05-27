package org.example.messageservice.controller;

import org.example.messageservice.model.Message;
import org.example.messageservice.service.MessageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    // create message
    @PostMapping
    public Message createMessage(@RequestBody Message message) {
        return messageService.createMessage(message);
    }

    // get all messages
    @GetMapping
    public List<Message> getAllMessages() {
        return messageService.getAllMessages();
    }
}
