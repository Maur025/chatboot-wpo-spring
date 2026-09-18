package com.kernotec.chatbootwp.web.client.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.kernotec.chatbootwp.common.enums.MetaMessageStatusEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessageTypeEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessagingProductEnum;
import com.kernotec.chatbootwp.common.enums.MetaRecipientTypeEnum;
import lombok.Builder;


@Builder
@JsonInclude(Include.NON_NULL)
public record WhatsappMessageRequest(
    @JsonProperty("messaging_product") MetaMessagingProductEnum messagingProduct,
    @JsonProperty("recipient_type") MetaRecipientTypeEnum recipientType, String to,
    MetaMessageTypeEnum type, TextMessageRequest text, MetaMessageStatusEnum status,
    @JsonProperty("message_id") String messageId,
    @JsonProperty("typing_indicator") TypingIndicatorRequest typingIndicator)
{

    public static WhatsappMessageRequest createTextMessage(String recipientPhoneNumber,
        String messageText)
    {
        return WhatsappMessageRequest.builder()
            .messagingProduct(MetaMessagingProductEnum.whatsapp)
            .recipientType(MetaRecipientTypeEnum.individual)
            .to(recipientPhoneNumber)
            .type(MetaMessageTypeEnum.text)
            .text(TextMessageRequest.builder()
                .body(messageText)
                .previewUrl(false)
                .build())
            .build();
    }

    public static WhatsappMessageRequest createStatusUpdate(MetaMessageStatusEnum status,
        String messageId, boolean withTypingIndicator)
    {
        WhatsappMessageRequest.WhatsappMessageRequestBuilder builder = WhatsappMessageRequest.builder()
            .messagingProduct(MetaMessagingProductEnum.whatsapp)
            .status(status)
            .messageId(messageId);

        if (withTypingIndicator) {
            builder.typingIndicator(TypingIndicatorRequest.builder()
                .type("text")
                .build());
        }

        return builder.build();
    }

    public static WhatsappMessageRequest cloneWithMessageId(WhatsappMessageRequest original,
        String messageId)
    {
        return WhatsappMessageRequest.builder()
            .messagingProduct(original.messagingProduct())
            .recipientType(original.recipientType())
            .to(original.to())
            .type(original.type())
            .text(original.text())
            .status(original.status())
            .messageId(messageId)
            .typingIndicator(original.typingIndicator())
            .build();
    }
}
