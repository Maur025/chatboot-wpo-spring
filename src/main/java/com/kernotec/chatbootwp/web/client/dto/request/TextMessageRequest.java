package com.kernotec.chatbootwp.web.client.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record TextMessageRequest(@JsonProperty("preview_url") boolean previewUrl, String body) {

}
