// inbound interface (from HTTP request)  / DDD: value object

package com.retarus.messages.dtos;

import com.retarus.messages.models.Message;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

public record CreateMessageRequest(
    @JsonProperty("recipientId") String senderId,
    String recipientId
) {
    // Convert to domain model
    public Message toModel() {
        return new Message(UUID.randomUUID(), senderId, recipientId);
    }
}
