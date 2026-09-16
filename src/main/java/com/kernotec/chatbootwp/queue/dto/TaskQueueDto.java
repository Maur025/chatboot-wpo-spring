package com.kernotec.chatbootwp.queue.dto;

import lombok.Builder;

@Builder
public record TaskQueueDto(String from, String fromUserId, String wamId, String timestamp,
                           String type, String body)
{

}
