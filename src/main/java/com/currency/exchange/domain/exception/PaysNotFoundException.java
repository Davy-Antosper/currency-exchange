package com.currency.exchange.domain.exception;

public class PaysNotFoundException extends RuntimeException {
    public PaysNotFoundException(String message) {
        super(message);
    }
}
