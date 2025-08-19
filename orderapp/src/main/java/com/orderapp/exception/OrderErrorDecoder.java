package com.orderapp.exception;

import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.stereotype.Component;

@Component
public class OrderErrorDecoder implements ErrorDecoder {
    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 404:
                if (methodKey.contains("InventoryProxyService")) {
                    return new InventoryNotFoundException("Inventory not found");
                } else if (methodKey.contains("ProductProxyService")) {
                    return new ProductNotFoundException("Product not found");
                }
                return new RuntimeException("Resource not found");
            default:
                return defaultErrorDecoder.decode(methodKey, response);
        }
    }
}
