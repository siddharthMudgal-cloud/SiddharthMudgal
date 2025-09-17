// outbound interface (to HTTP response) / DDD: value object

package com.retarus.messages.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.retarus.messages.models.Message;

public record MessageDto(
    @JsonProperty("recipientId") String senderId,
    String recipientId
) {
    // Factory method to create DTO (data transfer object) from Message
    public static MessageDto from(Message message) {
        return new MessageDto(message.getsenderId(), message.getRecipient());
    }
}
