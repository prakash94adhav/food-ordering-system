package com.food.ordering.system.domain.exception;

public class DomainException extends RuntimeException {

    public DomainException() {

    }

    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}
