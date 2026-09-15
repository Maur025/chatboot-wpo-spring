package com.kernotec.chatbootwp.web.client;

import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import com.kernotec.chatbootwp.web.client.dto.request.WhatsappMessageRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Slf4j
@Service
@RequiredArgsConstructor
public class WhatsappClientService {

    private final WpApiConfigProperties wpConfigProps;
    private final RestClient whatsappRestClient;

    public void sendTextMessage(String toPhoneNumber, String message) {
        WhatsappMessageRequest payload = WhatsappMessageRequest.createTextMessage(
            toPhoneNumber, message);

        handleTryCatch(
            () -> {
                String response = postToMessagesEndpoint(payload);

                log.info("Sent message to {}: {}", toPhoneNumber, response);
            }, "sending message to " + toPhoneNumber
        );
    }

    public void markMessageAsReadAndTyping(String wamId) {
        WhatsappMessageRequest payload = WhatsappMessageRequest.createStatusUpdate(
            "read", wamId, true);

        handleTryCatch(
            () -> {
                String response = postToMessagesEndpoint(payload);

                log.info("Updated message status to read for message ID {}: {}", wamId, response);
            }, "updating status to read for message ID " + wamId
        );
    }

    public String postToMessagesEndpoint(WhatsappMessageRequest payload) {
        return whatsappRestClient.post()
            .uri("/{phoneNumberId}/messages", wpConfigProps.getWpPhoneNumberId())
            .body(payload)
            .retrieve()
            .body(String.class);
    }

    public void handleTryCatch(Runnable codeToTry, String actionDescription) {
        try {
            codeToTry.run();
        } catch (HttpClientErrorException e) {
            log.error("Error occurred while {}: {}", actionDescription, e.getMessage());

            if (e.getStatusCode()
                .is5xxServerError())
            {
                throw e;
            }
        }
    }
}
