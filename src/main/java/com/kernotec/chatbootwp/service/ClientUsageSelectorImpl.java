package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import com.kernotec.chatbootwp.service.client.strategy.ClientUsageStrategy;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class ClientUsageSelectorImpl implements ClientUsageSelector {

    private final Map<ClientUsageTypeEnum, ClientUsageStrategy> availableModels;

    public ClientUsageSelectorImpl(List<ClientUsageStrategy> modelUsageStrategies) {

        this.availableModels = modelUsageStrategies.stream()
            .collect(Collectors.toMap(ClientUsageStrategy::getClientType, strategy -> strategy));
    }

    public ChatClient getChatClient(ClientUsageTypeEnum modelToUse) {
        return Optional.ofNullable(availableModels.get(modelToUse)
                .getChatClient())
            .orElseThrow(() -> new IllegalArgumentException("Model not found: " + modelToUse));
    }
}
