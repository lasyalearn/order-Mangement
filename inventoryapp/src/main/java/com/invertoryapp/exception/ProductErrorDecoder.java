package com.invertoryapp.exception;

import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class ProductErrorDecoder implements ErrorDecoder {
    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 404:
                if (methodKey.contains("ProductProxyService")) {
                    return new ProductNotFoundException("Product not found in Product Service");
                }
                return new InventoryNotFoundException("Resource not found");

            case 400:
                return new RuntimeException("Bad request to Product Service");

            default:
                return defaultErrorDecoder.decode(methodKey, response);
        }
    }
}
