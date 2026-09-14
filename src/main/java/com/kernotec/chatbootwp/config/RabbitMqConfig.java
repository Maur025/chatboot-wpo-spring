package com.kernotec.chatbootwp.config;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RabbitMqConfig {

    private final RabbitMqConfigProperties configProperties;

    @Bean
    public Queue mainQueue() {
        return QueueBuilder.durable(configProperties.getMainQueue())
            .deadLetterExchange(configProperties.getDlqExchange())
            .deadLetterRoutingKey(configProperties.getDlqRoutingKey())
            .build();
    }

    @Bean
    public DirectExchange mainExchange() {
        return new DirectExchange(configProperties.getMainExchange());
    }

    @Bean
    public Binding mainBinding(Queue mainQueue, DirectExchange mainExchange) {
        return BindingBuilder.bind(mainQueue)
            .to(mainExchange)
            .with(configProperties.getRoutingKey());
    }

    @Bean
    public Queue dlqQueue() {
        return QueueBuilder.durable(configProperties.getDlqQueue())
            .build();
    }

    @Bean
    public DirectExchange dlqExchange() {
        return new DirectExchange(configProperties.getDlqExchange());
    }

    @Bean
    public Binding dlqBinding(Queue dlqQueue, DirectExchange dlqExchange) {
        return BindingBuilder.bind(dlqQueue)
            .to(dlqExchange)
            .with(configProperties.getDlqRoutingKey());
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
