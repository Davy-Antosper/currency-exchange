package com.currency.exchange.domain.exception;

public class TauxNotFoundException extends RuntimeException {
    public TauxNotFoundException(String message) {
        super(message);
    }
}
