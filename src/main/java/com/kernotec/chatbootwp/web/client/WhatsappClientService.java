package com.kernotec.chatbootwp.web.client;

import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import com.kernotec.chatbootwp.web.client.dto.request.WhatsappMessageRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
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

        String response = whatsappRestClient.post()
            .uri("/{phoneNumberId}/messages", wpConfigProps.getWpAppId())
            .body(payload)
            .retrieve()
            .body(String.class);

        log.info("Sent message to {}: {}", toPhoneNumber, response);
    }
}
