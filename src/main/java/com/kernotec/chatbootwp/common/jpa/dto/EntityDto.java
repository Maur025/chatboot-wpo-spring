package com.kernotec.chatbootwp.common.jpa.dto;

import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntityDto implements IDto {

    private UUID id;
    private Boolean deleted;
}
