package com.kernotec.chatbootwp.web.client.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WhatsappMessageResponse(Boolean success,
                                      @JsonProperty("messaging_product") String messagingProduct,
                                      List<WpMessageContactResponse> contacts,
                                      List<WpMessageMessageResponse> messages)
{

}
