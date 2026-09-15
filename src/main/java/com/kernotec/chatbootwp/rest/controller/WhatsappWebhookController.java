package com.kernotec.chatbootwp.rest.controller;

import com.kernotec.chatbootwp.rest.ApiSpec.WhatsappWebhookSpec;
import com.kernotec.chatbootwp.rest.dto.request.HandleIncomingWebhookRequest;
import com.kernotec.chatbootwp.rest.dto.request.VerifyWebhookRequest;
import com.kernotec.chatbootwp.rest.dto.response.HandleIncomingWebhookResponse;
import com.kernotec.chatbootwp.service.WhatsappWebhookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(path = WhatsappWebhookSpec.BASE_PATH)
@RestController
@RequiredArgsConstructor
public class WhatsappWebhookController {

    private final WhatsappWebhookService whatsappWebhookService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<HandleIncomingWebhookResponse> handleIncomingWebhook(
        @Valid @RequestBody HandleIncomingWebhookRequest request)
    {
        whatsappWebhookService.handleWebhookEvent(request);

        return ResponseEntity.ok(HandleIncomingWebhookResponse.builder()
            .status("EVENT_RECEIVED")
            .build());
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> verifyWebhook(@RequestParam("hub.mode") String hubMode,
        @RequestParam("hub.challenge") String hubChallenge,
        @RequestParam("hub.verify_token") String hubVerifyToken)
    {
        String challenge = whatsappWebhookService.verifyWebhook(VerifyWebhookRequest.builder()
            .hubMode(hubMode)
            .hubChallenge(hubChallenge)
            .hubVerifyToken(hubVerifyToken)
            .build());

        return ResponseEntity.ok(challenge);
    }
}
