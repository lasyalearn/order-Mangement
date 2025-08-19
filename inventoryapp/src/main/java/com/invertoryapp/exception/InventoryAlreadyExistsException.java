package com.invertoryapp.exception;

public class InventoryAlreadyExistsException extends RuntimeException
{
    public InventoryAlreadyExistsException(String message) {
        super(message);
    }
}
