package com.kernotec.chatbootwp.rest.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record CompanyContactCreateRequest(UUID companyId, @NotNull String label,
                                          @NotNull String value, @NotNull String type)
{

}
