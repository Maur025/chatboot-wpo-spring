package com.kernotec.chatbootwp.service.client.strategy;

import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientUsageOllama implements ClientUsageStrategy {

    private final ChatClient ollamaClient;

    @Override
    public ChatClient getChatClient() {
        return ollamaClient;
    }

    @Override
    public ClientUsageTypeEnum getClientType() {
        return ClientUsageTypeEnum.OLLAMA;
    }
}
