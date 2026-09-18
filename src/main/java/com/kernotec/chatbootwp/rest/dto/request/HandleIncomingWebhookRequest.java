package com.kernotec.chatbootwp.rest.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.kernotec.chatbootwp.common.enums.MetaObjectEnum;
import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpEntryRequest;
import java.util.List;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record HandleIncomingWebhookRequest(MetaObjectEnum object, List<WpEntryRequest> entry) {

}
