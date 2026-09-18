package com.kernotec.chatbootwp.service.client.strategy;

import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import org.springframework.ai.chat.client.ChatClient;

public interface ClientUsageStrategy {

    ChatClient getChatClient();

    ClientUsageTypeEnum getClientType();
}
