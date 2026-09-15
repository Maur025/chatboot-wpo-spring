package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record WpMessageRequest(String from, @JsonProperty("from_user_id") String fromUserId,
                               String id, String timestamp, WpTextRequest text, String type)
{

}
