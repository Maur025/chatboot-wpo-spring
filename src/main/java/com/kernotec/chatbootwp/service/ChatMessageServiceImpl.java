package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.command.ChatGetOrCreateCmd;
import com.kernotec.chatbootwp.command.MessageCreateCmd;
import com.kernotec.chatbootwp.common.enums.MessageTypeEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessageStatusEnum;
import com.kernotec.chatbootwp.jpa.entity.Chat;
import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ChatMessageServiceImpl implements ChatMessageService {

    private final ChatGetOrCreateCmd chatGetOrCreateCmd;
    private final MessageCreateCmd messageCreateCmd;

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public void persistMessage(TaskQueueDto task, MessageTypeEnum messageType,
        MetaMessageStatusEnum status)
    {
        Chat chat = chatGetOrCreateCmd.execute(ChatGetOrCreateCmd.Request.builder()
            .fromIdentifier(task.from())
            .fromUserId(task.fromUserId())
            .build());

        messageCreateCmd.execute(MessageCreateCmd.Request.builder()
            .wamId(task.wamId())
            .timestamp(Long.valueOf(task.timestamp()))
            .bodyType(task.type())
            .body(task.body())
            .status(status)
            .messageType(messageType)
            .isBotRead(false)
            .wasReferred(false)
            .chatId(chat.getId())
            .build());
    }
}
