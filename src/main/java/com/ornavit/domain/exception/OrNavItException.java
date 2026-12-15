package com.ornavit.domain.exception;

public class OrNavItException extends RuntimeException {
    public OrNavItException(String message) {
        super(message);
    }

    public OrNavItException(String message, Throwable cause) {
        super(message, cause);
    }
}
