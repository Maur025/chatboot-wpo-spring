package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.kernotec.chatbootwp.common.enums.MetaMessageStatusEnum;
import java.util.List;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpStatusRequest(String id, MetaMessageStatusEnum status, String timestamp,
                              @JsonProperty("recipient_id") String recipientId,
                              @JsonProperty("group_id") String groupId,
                              WpStatusConversationRequest conversation,
                              WpStatusPricingRequest pricing, List<WpStatusErrorRequest> errors)
{

}
