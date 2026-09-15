package com.kernotec.chatbootwp.web.client.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record WhatsappMessageRequest(@JsonProperty("messaging_product") String messagingProduct,
                                     @JsonProperty("recipient_type") String recipientType,
                                     String to, String type, TextMessageRequest text)
{

    public static WhatsappMessageRequest createTextMessage(String recipientPhoneNumber,
        String messageText)
    {
        return WhatsappMessageRequest.builder()
            .messagingProduct("whatsapp")
            .recipientType("individual")
            .to(recipientPhoneNumber)
            .type("text")
            .text(TextMessageRequest.builder()
                .body(messageText)
                .previewUrl(false)
                .build())
            .build();
    }
}
