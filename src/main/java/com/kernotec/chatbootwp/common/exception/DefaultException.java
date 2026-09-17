package com.kernotec.chatbootwp.common.exception;

import lombok.Getter;

@Getter
public class DefaultException extends RuntimeException implements IException {

    private final Integer code;

    public DefaultException(Integer code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }

    public DefaultException(Integer code, String message) {
        this(code, message, null);
    }

    public DefaultException() {
        this(500, "INTERNAL_SERVER_ERROR");
    }
}
