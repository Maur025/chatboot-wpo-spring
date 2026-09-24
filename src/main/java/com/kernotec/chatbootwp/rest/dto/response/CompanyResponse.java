package com.kernotec.chatbootwp.rest.dto.response;

import java.util.UUID;

public record CompanyResponse(UUID id, String name, String initials, String whoWeAre, String view,
                              String mission, String ourMotivation, String ourValues,
                              String website, String address)
{

}
