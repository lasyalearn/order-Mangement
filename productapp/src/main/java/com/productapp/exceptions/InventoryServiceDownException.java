package com.productapp.exceptions;

public class InventoryServiceDownException extends RuntimeException
{
    public InventoryServiceDownException(String message) {
        super(message);
    }
}
