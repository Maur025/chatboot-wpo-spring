package com.kernotec.chatbootwp.queue;

import com.kernotec.chatbootwp.config.RabbitMqConfigProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QueueTaskPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final RabbitMqConfigProperties configProperties;

    public void publish(Object payload) {
        rabbitTemplate.convertAndSend(
            configProperties.getMainExchange(), configProperties.getRoutingKey(), payload);
    }
}
