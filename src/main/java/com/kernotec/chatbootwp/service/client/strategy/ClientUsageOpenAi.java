package com.kernotec.chatbootwp.service.client.strategy;

import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientUsageOpenAi implements ClientUsageStrategy {

    private final ChatClient openAiClient;

    @Override
    public ChatClient getChatClient() {
        return openAiClient;
    }

    @Override
    public ClientUsageTypeEnum getClientType() {
        return ClientUsageTypeEnum.OPENAI;
    }
}

