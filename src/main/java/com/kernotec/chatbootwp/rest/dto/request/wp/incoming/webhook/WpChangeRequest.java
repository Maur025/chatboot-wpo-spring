package com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.kernotec.chatbootwp.common.enums.MetaChangeFieldEnum;
import lombok.Builder;

@Builder
@JsonInclude(Include.NON_NULL)
public record WpChangeRequest(WpValueRequest value, MetaChangeFieldEnum field) {

}
