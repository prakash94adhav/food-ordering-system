package com.food.ordering.system.payment.service.domain.exception;

import com.food.ordering.system.domain.exception.DomainException;

public class PaymentDomainException extends DomainException {
    public PaymentDomainException() {
    }

    public PaymentDomainException(String message, Throwable cause) {
        super(message, cause);
    }
}
