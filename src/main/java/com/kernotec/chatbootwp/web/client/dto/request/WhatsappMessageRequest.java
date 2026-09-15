package com.kernotec.chatbootwp.web.client.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;


@Builder
@JsonInclude(Include.NON_NULL)
public record WhatsappMessageRequest(@JsonProperty("messaging_product") String messagingProduct,
                                     @JsonProperty("recipient_type") String recipientType,
                                     String to, String type, TextMessageRequest text, String status,
                                     @JsonProperty("message_id") String messageId, @JsonProperty(
    "typing_indicator") TypingIndicatorRequest typingIndicator)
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

    public static WhatsappMessageRequest createStatusUpdate(String status, String messageId,
        boolean withTypingIndicator)
    {
        WhatsappMessageRequest.WhatsappMessageRequestBuilder builder = WhatsappMessageRequest.builder()
            .messagingProduct("whatsapp")
            .status(status)
            .messageId(messageId);

        if (withTypingIndicator) {
            builder.typingIndicator(TypingIndicatorRequest.builder()
                .type("text")
                .build());
        }

        return builder.build();
    }

    public static WhatsappMessageRequest createStatusUpdate(String status, String messageId)
    {
        return createStatusUpdate(status, messageId, false);
    }
}
