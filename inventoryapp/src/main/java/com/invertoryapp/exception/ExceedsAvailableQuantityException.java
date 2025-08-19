package com.invertoryapp.exception;

public class ExceedsAvailableQuantityException extends RuntimeException
{
    public ExceedsAvailableQuantityException(String message) {
        super(message);
    }
}
