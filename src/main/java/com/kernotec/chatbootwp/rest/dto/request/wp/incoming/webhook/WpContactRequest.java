package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record WpContactRequest(WpProfileRequest profile, @JsonProperty("wa_id") String waId,
                               @JsonProperty("user_id") String userId)
{

}
