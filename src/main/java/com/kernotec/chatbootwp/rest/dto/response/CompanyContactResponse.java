package com.kernotec.chatbootwp.rest.dto.response;

import java.util.UUID;

public record CompanyContactResponse(UUID id, String label, String value, String type,
                                     Double price)
{

}
