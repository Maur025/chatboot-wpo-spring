package com.kernotec.chatbootwp.common.jpa.entity;

import java.io.Serializable;

public interface Identifiable<ID extends Serializable> extends Serializable {

    ID getId();

    default boolean isNew() {
        return getId() == null;
    }
}
