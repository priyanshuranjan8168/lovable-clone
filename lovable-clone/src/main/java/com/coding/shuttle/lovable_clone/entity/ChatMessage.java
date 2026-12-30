package com.coding.shuttle.lovable_clone.entity;

import com.coding.shuttle.lovable_clone.enums.MessageRole;
import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessage {
    Long id;
    ChatSession chatSession;

    MessageRole role;

    String content;

    String toolCalls;

    Integer tokensUsed;

    Instant createdAt;

}
