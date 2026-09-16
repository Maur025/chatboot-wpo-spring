package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.rest.dto.request.HandleIncomingWebhookRequest;
import com.kernotec.chatbootwp.rest.dto.request.VerifyWebhookRequest;
import jakarta.validation.Valid;

public interface WhatsappWebhookService {

    String verifyWebhook(@Valid VerifyWebhookRequest request);

    void handleWebhookEvent(@Valid HandleIncomingWebhookRequest request);
}
