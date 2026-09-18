package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.common.util.TimestampUtil;
import com.kernotec.chatbootwp.jpa.service.MessageService;
import java.util.List;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomChatMemory implements ChatMemory {

    private static final int CONTEXT_HOURS = 24;
    private final MessageService messageService;

    @Override
    public void add(String conversationId, List<Message> messages) {

    }

    @Override
    public List<Message> get(String conversationId) {
        long startTime = getStartTime();

        List<com.kernotec.chatbootwp.jpa.entity.Message> dbMessages = messageService.findByFromIdentifierAndTimestamp(
            conversationId, startTime);

        return dbMessages.stream()
            .map(this::mapToSpringAiMessage)
            .toList();
    }

    @Override
    public void clear(String conversationId) {

    }

    private long getStartTime() {
        return TimestampUtil.getCurrentTimestamp() - TimestampUtil.getHourAsSeconds(CONTEXT_HOURS);
    }

    private Message mapToSpringAiMessage(com.kernotec.chatbootwp.jpa.entity.Message entity) {
        return switch (entity.getMessageType()) {
            case INCOMING -> new UserMessage(entity.getBody());
            case OUTGOING -> new AssistantMessage(entity.getBody());
        };
    }
}
