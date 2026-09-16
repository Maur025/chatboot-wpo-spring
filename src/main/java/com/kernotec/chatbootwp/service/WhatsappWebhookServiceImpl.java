package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import com.kernotec.chatbootwp.queue.QueueTaskPublisher;
import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import com.kernotec.chatbootwp.rest.dto.request.HandleIncomingWebhookRequest;
import com.kernotec.chatbootwp.rest.dto.request.VerifyWebhookRequest;
import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpChangeRequest;
import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpMessageRequest;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Slf4j
public class WhatsappWebhookServiceImpl implements WhatsappWebhookService {

    private final WpApiConfigProperties wpApiConfigProperties;
    private final QueueTaskPublisher queueTaskPublisher;

    public String verifyWebhook(@Valid VerifyWebhookRequest request) {
        if (!request.hubMode()
            .equals("subscribe") || !request.hubVerifyToken()
            .equals(wpApiConfigProperties.getWpVerifyToken()))
        {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        log.info("Webhook verified successfully");
        return request.hubChallenge();
    }

    public void handleWebhookEvent(HandleIncomingWebhookRequest request) {
        log.info("Received a new webhook event");

        if (request.entry()
            .isEmpty())
        {
            log.debug("Nothing to process, entry is empty");
            return;
        }

        for (WpChangeRequest change : request.entry()
            .getFirst()
            .changes()) {

            List<WpMessageRequest> messages = Objects.requireNonNullElse(
                change.value()
                    .messages(), List.of()
            );

            for (WpMessageRequest message : messages) {

                if (message.text() == null) {
                    log.debug("Skipping message without text content, type={}", message.type());
                    continue;
                }

                queueTaskPublisher.publish(TaskQueueDto.builder()
                    .from(message.from())
                    .fromUserId(message.fromUserId())
                    .wamId(message.id())
                    .timestamp(message.timestamp())
                    .type(message.type())
                    .body(message.text()
                        .body())
                    .build());
            }
        }
    }
}
