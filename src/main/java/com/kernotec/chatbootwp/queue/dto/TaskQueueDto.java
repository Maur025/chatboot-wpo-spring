package com.kernotec.chatbootwp.queue.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record TaskQueueDto(@NotBlank String name, String description) {

}
