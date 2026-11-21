package com.mortgagehub.product.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mortgagehub.product.entity.Product;

/**
 * REPOSITORY: the data-access layer. We write only an interface; Spring Data JPA builds
 * the implementation at startup. JpaRepository already gives save, findById, findAll,
 * deleteById, count and more.
 *
 * existsByName is a "derived query": Spring reads the method name and generates
 * SELECT ... WHERE Name = ? for us. SQL Server's default collation is case-insensitive,
 * so 'vehicle loan' also matches 'Vehicle Loan'.
 */
public interface ProductRepository extends JpaRepository<Product, UUID> {

    boolean existsByname(String name);
}
