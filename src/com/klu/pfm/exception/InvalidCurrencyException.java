 package com.klu.pfm.exception;

public class InvalidCurrencyException extends Exception {

    private static final long serialVersionUID = 1L;

    public InvalidCurrencyException() {
        super("Invalid currency amount entered.");
    }

    public InvalidCurrencyException(String message) {
        super(message);
    }
}