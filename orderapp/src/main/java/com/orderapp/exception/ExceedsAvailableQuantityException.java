package com.orderapp.exception;

public class ExceedsAvailableQuantityException extends RuntimeException
{
    public ExceedsAvailableQuantityException(String message) {
        super(message);
    }
}
