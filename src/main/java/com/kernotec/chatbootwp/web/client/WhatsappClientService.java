package com.kernotec.chatbootwp.web.client;

import com.kernotec.chatbootwp.common.enums.MetaMessageStatusEnum;
import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import com.kernotec.chatbootwp.web.client.dto.request.WhatsappMessageRequest;
import com.kernotec.chatbootwp.web.client.dto.response.WhatsappMessageResponse;
import java.util.function.Supplier;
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

    public WhatsappMessageRequest sendTextMessage(String toPhoneNumber, String message) {
        WhatsappMessageRequest payload = WhatsappMessageRequest.createTextMessage(
            toPhoneNumber, message);

        WhatsappMessageResponse response = handleTryCatch(
            () -> postToMessagesEndpoint(payload),
            "sending message to " + toPhoneNumber
        );

        log.info("Sent message to {}: {}", toPhoneNumber, response);

        return WhatsappMessageRequest.cloneWithMessageId(
            payload, response.messages()
                .getFirst()
                .id()
        );
    }

    public void markMessageAsReadAndTyping(String wamId) {
        WhatsappMessageRequest payload = WhatsappMessageRequest.createStatusUpdate(
            MetaMessageStatusEnum.read, wamId, true);

        WhatsappMessageResponse response = handleTryCatch(
            () -> postToMessagesEndpoint(payload),
            "updating status to read for message ID " + wamId
        );

        log.info("Updated message status to read for message ID {}: {}", wamId, response);
    }

    public WhatsappMessageResponse postToMessagesEndpoint(WhatsappMessageRequest payload) {
        return whatsappRestClient.post()
            .uri("/{phoneNumberId}/messages", wpConfigProps.getWpPhoneNumberId())
            .body(payload)
            .retrieve()
            .body(WhatsappMessageResponse.class);
    }

    public WhatsappMessageResponse handleTryCatch(Supplier<WhatsappMessageResponse> codeToTry,
        String actionDescription)
    {
        try {
            return codeToTry.get();
        } catch (HttpClientErrorException e) {
            log.error("Error occurred while {}: {}", actionDescription, e.getMessage());

            if (e.getStatusCode()
                .is5xxServerError())
            {
                throw e;
            }
        }

        return null;
    }
}
