package com.kernotec.chatbootwp.common.command;

import jakarta.validation.Valid;

public interface ICommand<E, R> {

    R execute(@Valid E e);
}
