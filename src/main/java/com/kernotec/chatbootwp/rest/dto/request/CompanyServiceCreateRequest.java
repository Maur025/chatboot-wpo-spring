package com.kernotec.chatbootwp.rest.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record CompanyServiceCreateRequest(@NotNull String name, String description) {

}
