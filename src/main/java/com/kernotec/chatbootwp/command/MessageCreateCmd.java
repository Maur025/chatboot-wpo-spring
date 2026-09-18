package com.kernotec.chatbootwp.command;

import com.kernotec.chatbootwp.common.command.AbstractTransactionalRequiredCommand;
import com.kernotec.chatbootwp.common.enums.MessageTypeEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessageStatusEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessageTypeEnum;
import com.kernotec.chatbootwp.jpa.entity.Message;
import com.kernotec.chatbootwp.jpa.service.MessageService;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MessageCreateCmd extends
    AbstractTransactionalRequiredCommand<MessageCreateCmd.Request, Message>
{

    private final MessageService messageService;

    @Override
    protected Message run(Request request) {
        var message = new Message();

        message.setWamId(request.wamId());
        message.setTimestamp(request.timestamp());
        message.setBodyType(request.bodyType());
        message.setBody(request.body());
        message.setStatus(request.status());
        message.setMessageType(request.messageType());
        message.setBotRead(request.isBotRead());
        message.setWasReferred(request.wasReferred());
        message.setChatId(request.chatId());

        message = messageService.save(message);
        return message;
    }

    @Builder
    public record Request(@NotNull String wamId, @NotNull Long timestamp,
                          @NotNull MetaMessageTypeEnum bodyType, @NotNull String body,
                          @NotNull MetaMessageStatusEnum status,
                          @NotNull MessageTypeEnum messageType, @NotNull Boolean isBotRead,
                          @NotNull Boolean wasReferred, @NotNull UUID chatId)
    {

    }
}