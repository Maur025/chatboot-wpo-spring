package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpContactNameRequest(@JsonProperty("formatted_name") String formattedName,
                                   @JsonProperty("first_name") String firstName,
                                   @JsonProperty("last_name") String lastName,
                                   @JsonProperty("middle_name") String middleName, String suffix,
                                   String prefix)
{

}
