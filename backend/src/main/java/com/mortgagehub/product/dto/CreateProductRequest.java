package com.mortgagehub.product.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO for what the API RECEIVES when creating a product.
 *
 * The annotations are Bean Validation rules. They run when the controller parameter is
 * marked @Valid; a broken rule makes Spring answer 400 Bad Request before your code runs.
 *
 * Three layers guard the same data: Angular form (friendly), this DTO (API contract),
 * SQL constraints (last line of defence). The DB column allows up to 999.99; the API is
 * stricter on purpose.
 */
public record CreateProductRequest(

        @NotBlank(message = "name is required")
        @Size(max = 100, message = "name must be at most 100 characters")
        String name,

        @NotNull(message = "interestRate is required")
        @DecimalMin(value = "0.00", message = "interestRate cannot be negative")
        @DecimalMax(value = "99.99", message = "interestRate must be at most 99.99")
        BigDecimal interestRate) {
}
