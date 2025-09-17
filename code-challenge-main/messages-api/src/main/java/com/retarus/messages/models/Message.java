// domain model /  / DDD: entity

// HTTP Request → CreateMessageRequest (Value Object)
//                      ↓
//                   Message (Domain Model)
//                      ↓
//                  MessageDto (Value Object) → HTTP Response

package com.retarus.messages.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "messages")
public class Message {
    @Id
    private UUID id;
    private String senderId;
    private String recipientId;

    // Default constructor required by JPA
    public Message() {}

    public Message(UUID id, String senderId, String recipientId) {
        this.id = id;
        this.senderId = senderId;
        this.recipientId = recipientId;
    }

    // Getters and setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getsenderId() {
        return senderId;
    }

    public void setsenderId(String senderId) {
        this.senderId = senderId;
    }

    public String getRecipient() {
        return recipientId;
    }

    public void setRecipient(String recipientId) {
        this.recipientId = recipientId;
    }
}
