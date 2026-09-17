package com.kernotec.chatbootwp.common.exception;

public class ResourceNotFoundException extends DefaultException {

    public ResourceNotFoundException(String resource) {
        super(404, String.format("%s not found.", resource));
    }

    public ResourceNotFoundException() {
        this("Resource");
    }
}
