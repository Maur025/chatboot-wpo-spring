package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Builder;

@Builder
public record WpValueRequest(@JsonProperty("messaging_product") String messagingProduct,
                             WpMetadataRequest metadata, List<WpContactRequest> contacts,
                             List<WpMessageRequest> messages)
{

}
