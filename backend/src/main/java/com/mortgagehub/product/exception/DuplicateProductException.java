package com.mortgagehub.product.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * A custom (unchecked) exception for a business rule: product names are unique.
 * @ResponseStatus tells Spring MVC to answer HTTP 409 Conflict whenever this escapes
 * a controller. A proper global error handler (@RestControllerAdvice) comes later.
 */
@ResponseStatus(HttpStatus.CONFLICT)
@SuppressWarnings("serial")
public class DuplicateProductException extends RuntimeException {

    public DuplicateProductException(String name) {
        super("A product named '" + name + "' already exists");
    }
}
