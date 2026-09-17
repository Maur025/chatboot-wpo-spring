package com.kernotec.chatbootwp.common.command;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

public abstract class AbstractTransactionalRequiredCommand<E, R> extends AbstractCommand<E, R> {

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public R execute(E e) {
        return super.execute(e);
    }
}
