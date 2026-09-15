package com.kernotec.chatbootwp.rest.dto.request;

import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpEntryRequest;
import java.util.List;
import lombok.Builder;

@Builder
public record HandleIncomingWebhookRequest(String object, List<WpEntryRequest> entry) {

}
