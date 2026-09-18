package com.kernotec.chatbootwp.service.client.strategy;

import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientUsageGemini implements ClientUsageStrategy {

    private final ChatClient geminiClient;

    @Override
    public ChatClient getChatClient() {
        return geminiClient;
    }

    @Override
    public ClientUsageTypeEnum getClientType() {
        return ClientUsageTypeEnum.GEMINI;
    }
}
