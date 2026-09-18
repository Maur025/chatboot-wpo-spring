package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.kernotec.chatbootwp.common.enums.MetaPricingModelEnum;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpStatusPricingRequest(Boolean billable, @JsonProperty(
    "pricing_model") MetaPricingModelEnum pricingModel, String category)
{

}
