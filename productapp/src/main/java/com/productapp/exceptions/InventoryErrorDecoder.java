package com.productapp.exceptions;

import feign.Response;
import feign.codec.ErrorDecoder;
import feign.FeignException;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import com.productapp.exceptions.InvenotryNotFoundException;
public class InventoryErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 404:
                return new InvenotryNotFoundException("Inventory not found in Inventory Service");
            case 400:
                return new BadRequestException("Bad Request - Inventory Service");
            default:
                return FeignException.errorStatus(methodKey, response);
        }
    }
}