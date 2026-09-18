package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpMetadataRequest(@JsonProperty("display_phone_number") String displayPhoneNumber,
                                @JsonProperty("phone_number_id") String phoneNumberId)
{

}
