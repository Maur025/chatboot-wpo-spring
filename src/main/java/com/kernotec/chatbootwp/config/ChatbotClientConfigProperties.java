package com.kernotec.chatbootwp.config;

import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "chatbot-client-config")
@Getter
@Setter
public class ChatbotClientConfigProperties {

    private ClientUsageTypeEnum mainAiClient;
}
