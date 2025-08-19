package com.invertoryapp.exception;

public class ProductNotFoundException extends RuntimeException
{

    public ProductNotFoundException(String message) {
        super(message);
    }

}
