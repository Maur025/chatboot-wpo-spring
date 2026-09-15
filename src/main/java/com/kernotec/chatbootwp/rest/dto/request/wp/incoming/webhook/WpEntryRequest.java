package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import java.util.List;
import lombok.Builder;

@Builder
public record WpEntryRequest(String id, List<WpChangeRequest> changes) {

}
