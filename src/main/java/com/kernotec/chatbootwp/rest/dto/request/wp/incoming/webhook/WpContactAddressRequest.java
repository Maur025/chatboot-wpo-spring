package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpContactAddressRequest(String city, String country,
                                      @JsonProperty("country_code") String countryCode,
                                      String state, String street, String type, String zip)
{

}
