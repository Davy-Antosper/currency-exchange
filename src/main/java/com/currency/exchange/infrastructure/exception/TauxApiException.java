package com.currency.exchange.infrastructure.exception;

public class TauxApiException extends RuntimeException {
    public TauxApiException(String message) {
        super(message);
    }
}
