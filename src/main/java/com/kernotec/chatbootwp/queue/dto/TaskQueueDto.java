package com.kernotec.chatbootwp.queue.dto;

import com.kernotec.chatbootwp.common.enums.MetaMessageTypeEnum;
import lombok.Builder;

@Builder
public record TaskQueueDto(String from, String fromUserId, String wamId, String timestamp,
                           MetaMessageTypeEnum type, String body)
{

}
