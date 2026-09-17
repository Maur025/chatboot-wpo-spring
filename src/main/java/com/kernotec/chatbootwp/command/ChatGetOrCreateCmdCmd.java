package com.kernotec.chatbootwp.command;

import com.kernotec.chatbootwp.common.command.AbstractTransactionalRequiredCommand;
import com.kernotec.chatbootwp.jpa.entity.Chat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ChatGetOrCreateCmdCmd extends
    AbstractTransactionalRequiredCommand<ChatGetOrCreateCmdCmd.Request, Chat>
{

    @Override
    protected Chat run(Request request) {
        return null;
    }

    @Builder
    public record Request(@NotNull @NotBlank String from, @NotNull @NotBlank String fromUserId) {

    }
}