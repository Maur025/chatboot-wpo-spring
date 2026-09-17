package com.kernotec.chatbootwp.common.command;

public abstract class AbstractCommand<E, R> implements ICommand<E, R> {

    @Override
    public R execute(E e) {
        validate(e);
        return run(e);
    }

    protected void validate(E e) {
        // ADD CUSTOM VALIDATION
    }

    protected abstract R run(E e);
}
