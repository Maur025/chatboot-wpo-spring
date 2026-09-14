package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import com.kernotec.chatbootwp.rest.dto.request.VerifyWebhookRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Slf4j
public class WhatsappWebhookService {

    private final WpApiConfigProperties wpApiConfigProperties;

    public String verifyWebhook(VerifyWebhookRequest request) {
        if (!request.hubMode()
            .equals("subscribe") || !request.hubVerifyToken()
            .equals(wpApiConfigProperties.getWpVerifyToken()))
        {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        log.info("Webhook verified successfully");
        return request.hubChallenge();
    }

    public void handleWebhookEvent(String payload) {
        log.info("Received webhook event: {}", payload);

    }
}
