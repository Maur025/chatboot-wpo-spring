package com.kernotec.chatbootwp.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "rabbit-mq-queue-config")
@Getter
@Setter
public class RabbitMqConfigProperties {

    private String mainQueue;
    private String mainExchange;
    private String routingKey;

    private String dlqQueue;
    private String dlqExchange;
    private String dlqRoutingKey;
}