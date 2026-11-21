package com.mortgagehub.product.exception;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Thrown when a product id does not exist. Spring answers HTTP 404 Not Found. */
@ResponseStatus(HttpStatus.NOT_FOUND)
@SuppressWarnings("serial")
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(UUID id) {
        super("Product " + id + " not found");
    }
}
