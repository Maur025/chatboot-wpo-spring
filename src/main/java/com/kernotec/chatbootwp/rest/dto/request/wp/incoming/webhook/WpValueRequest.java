package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.kernotec.chatbootwp.common.enums.MetaMessagingProductEnum;
import java.util.List;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpValueRequest(
    @JsonProperty("messaging_product") MetaMessagingProductEnum messagingProduct,
    WpMetadataRequest metadata, List<WpContactRequest> contacts, List<WpMessageRequest> messages,
    List<WpStatusRequest> statuses)
{

}
