package org.example.messageservice.service;

import org.example.messageservice.config.RabbitConfig;
import org.example.messageservice.model.Message;
import org.example.messageservice.repository.MessageRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final RabbitTemplate rabbitTemplate;

    public MessageService(
            MessageRepository messageRepository,
            RabbitTemplate rabbitTemplate
    ) {
        this.messageRepository = messageRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    // save + publish event
    public Message createMessage(Message message) {

        Message savedMessage = messageRepository.save(message);

        // send event to rabbitmq
        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                RabbitConfig.ROUTING_KEY,
                savedMessage.getContent()
        );

        return savedMessage;
    }

    // get all messages
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }
}
