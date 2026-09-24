package com.kernotec.chatbootwp.rest.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.UUID;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record CompanyServiceResponse(UUID id, String name, String description) {

}
