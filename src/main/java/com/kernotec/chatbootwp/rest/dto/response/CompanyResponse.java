package com.kernotec.chatbootwp.rest.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.UUID;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record CompanyResponse(UUID id, String name, String initials, String whoWeAre, String view,
                              String mission, String ourMotivation, String ourValues,
                              String website, String email, String phone, String address,
                              String otherSocialLinks)
{

}
