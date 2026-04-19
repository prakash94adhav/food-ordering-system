package com.food.ordering.system.payment.service.domain.exception;

import com.food.ordering.system.domain.exception.DomainException;

public class PaymentNotFoundException extends DomainException {
    public PaymentNotFoundException() {
    }

    public PaymentNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
