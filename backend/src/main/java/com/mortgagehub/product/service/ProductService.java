package com.mortgagehub.product.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mortgagehub.product.dto.CreateProductRequest;
import com.mortgagehub.product.dto.ProductResponse;
import com.mortgagehub.product.entity.Product;
import com.mortgagehub.product.exception.DuplicateProductException;
import com.mortgagehub.product.exception.ProductNotFoundException;
import com.mortgagehub.product.repository.ProductRepository;

/**
 * SERVICE: the business-logic layer. Rules live here (not in the controller, not in SQL
 * alone). This is also the class we unit-test, because it has logic and no web or DB code.
 *
 * Constructor injection: Spring sees the single constructor and passes in the repository
 * bean (a Spring-managed object). The field is final, so it can never be null, and a test
 * can simply call "new ProductService(fakeRepository)".
 */
@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // readOnly = true: a hint that this method only reads, which lets the DB layer optimise.
    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return repository.findAll().stream()
                .map(ProductResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(UUID id) {
        return repository.findById(id)
                .map(ProductResponse::from)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // @Transactional: everything in the method succeeds together or is rolled back together.
    @Transactional
    public ProductResponse create(CreateProductRequest request) {
        String name = request.name().trim();
        if (repository.existsByname(name)) {
            throw new DuplicateProductException(name);
        }
        Product saved = repository.save(new Product(name, request.interestRate()));
        return ProductResponse.from(saved);
    }
}
