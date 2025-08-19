package com.productapp.exceptions;

public class InvenotryNotFoundException extends RuntimeException
{
    public InvenotryNotFoundException(String message) {
        super(message);
    }
}
