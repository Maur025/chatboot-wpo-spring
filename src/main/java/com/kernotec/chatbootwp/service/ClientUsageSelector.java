package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import org.springframework.ai.chat.client.ChatClient;

public interface ClientUsageSelector {

    ChatClient getChatClient(ClientUsageTypeEnum modelToUse);
}
