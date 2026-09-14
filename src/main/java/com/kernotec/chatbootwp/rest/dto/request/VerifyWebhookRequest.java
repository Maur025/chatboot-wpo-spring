package com.kernotec.chatbootwp.rest.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record VerifyWebhookRequest(@NotNull @NotBlank String hubMode,
                                   @NotNull @NotBlank String hubChallenge,
                                   @NotNull @NotBlank String hubVerifyToken)
{

}
