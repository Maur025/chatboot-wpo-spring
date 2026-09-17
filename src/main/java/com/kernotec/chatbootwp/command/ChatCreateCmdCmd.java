package com.kernotec.chatbootwp.command;

import com.kernotec.chatbootwp.common.command.AbstractTransactionalRequiredCommand;
import com.kernotec.chatbootwp.jpa.entity.Chat;
import com.kernotec.chatbootwp.jpa.service.ChatService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ChatCreateCmdCmd extends
    AbstractTransactionalRequiredCommand<ChatCreateCmdCmd.Request, Chat>
{

    private final ChatService chatService;

    @Override
    protected Chat run(Request request) {
        var chat = new Chat();

        chat.setFrom(request.from());
        chat.setFromUserId(request.fromUserId());

        chat = chatService.save(chat);
        return chat;
    }

    @Builder
    public record Request(@NotNull @NotBlank String from, @NotNull @NotBlank String fromUserId) {

    }
}