package com.devcodes.projects.lovable_clone.entity;

import com.devcodes.projects.lovable_clone.enums.MessageRole;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class ChatMessage {

    Long id;
    ChatSession chatSession;

    String content;

    MessageRole messageRole;

    String toolCalls; // JSON array of tools used

    Integer tokenUsed;
    Instant createdAt;
}

