package com.retarus.messages.controllers;

import com.retarus.messages.models.Message;
import com.retarus.messages.repositories.MessageRepository;
import com.retarus.messages.dtos.MessageDto;
import com.retarus.messages.dtos.CreateMessageRequest;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/messages")
public class MessageController {
    private final MessageRepository repository;

    public MessageController(MessageRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void init() {
        // Add sample data only if the repository is empty
        if (repository.count() == 0) {
            repository.saveAll(List.of(
                new Message(UUID.randomUUID(), "usr-1", "usr-2"),
                new Message(UUID.randomUUID(), "usr-3", "usr-2"),
                new Message(UUID.randomUUID(), "usr-3", "usr-1"),
                new Message(UUID.randomUUID(), "usr-2", "usr-3")
            ));
        }
    }

    @GetMapping
    public List<MessageDto> getMessages() {
        // this uses a custom "serializer"
        return repository.findAll().stream()
            .map(MessageDto::from)  // Using method reference!
            .toList();
    }

    @GetMapping("/{senderId}")
    public Message getMessage(@PathVariable String senderId) {
        // we can also just render the model object directly, which will serialize _all_ fields
        return repository.findMessage(senderId);
    }

    @PostMapping
    public MessageDto createMessage(@RequestBody CreateMessageRequest request) {
        // Request DTO -> Domain Model -> Save -> Response DTO
        Message message = request.toModel();
        Message saved = repository.save(message);
        return MessageDto.from(saved);
    }
}
