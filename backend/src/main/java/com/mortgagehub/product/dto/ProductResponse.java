package com.mortgagehub.product.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.mortgagehub.product.entity.Product;

/**
 * DTO (Data Transfer Object) for what the API SENDS OUT. A Java record is an immutable
 * data holder: the compiler writes the constructor, getters (id(), name()...), equals,
 * hashCode and toString.
 *
 * Why not return the Product entity directly? The entity is a database detail. If it
 * changes (a new column, a lazy relation), your public JSON would change or break. The
 * DTO is the contract with the Angular app.
 */
public record ProductResponse(UUID id, String name, BigDecimal interestRate, boolean active) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getInterestRate(),
                product.isActive());
    }
}
