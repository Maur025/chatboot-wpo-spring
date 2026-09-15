package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import lombok.Builder;

@Builder
public record WpTextRequest(String body) {

}
