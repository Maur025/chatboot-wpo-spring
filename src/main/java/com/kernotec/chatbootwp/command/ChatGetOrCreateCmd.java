package com.kernotec.chatbootwp.command;

import com.kernotec.chatbootwp.common.command.AbstractTransactionalRequiredCommand;
import com.kernotec.chatbootwp.jpa.entity.Chat;
import com.kernotec.chatbootwp.jpa.service.ChatService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Optional;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ChatGetOrCreateCmd extends
    AbstractTransactionalRequiredCommand<ChatGetOrCreateCmd.Request, Chat>
{

    private final ChatService chatService;
    private final ChatCreateCmd chatCreateCmd;

    @Override
    protected Chat run(Request request) {

        Optional<Chat> chatOptional = chatService.findByFromIdentifier(request.fromIdentifier());

        return chatOptional.orElseGet(() -> chatCreateCmd.execute(ChatCreateCmd.Request.builder()
            .fromIdentifier(request.fromIdentifier())
            .fromUserId(request.fromUserId())
            .build()));

    }

    @Builder
    public record Request(@NotNull @NotBlank String fromIdentifier, String fromUserId) {

    }
}