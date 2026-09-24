package com.kernotec.chatbootwp.rest.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record CompanyCreateRequest(@NotNull String name, String initials, String whoWeAre,
                                   String view, String mission, String ourMotivation,
                                   String ourValues, String website, String email, String phone,
                                   String address, String otherSocialLinks,
                                   @NotNull List<CompanyServiceCreateRequest> services)
{

}
