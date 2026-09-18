package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpMessageContactRequest(List<WpContactAddressRequest> addresses, String birthday,
                                      List<WpContactEmailRequest> emails, WpContactNameRequest name,
                                      WpContactOrgRequest org, List<WpContactPhoneRequest> phones,
                                      List<WpContactUrlRequest> urls)
{

}
