package com.mortgagehub.product.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mortgagehub.product.dto.CreateProductRequest;
import com.mortgagehub.product.dto.ProductResponse;
import com.mortgagehub.product.service.ProductService;

import jakarta.validation.Valid;

/**
 * CONTROLLER: the web layer. It only translates HTTP to Java and back: reads the URL,
 * the JSON body and the status code. No business rules here.
 *
 * Request flow:  HTTP request -> DispatcherServlet -> this controller -> service
 *                -> repository -> Hibernate -> JDBC -> SQL Server, and back as JSON.
 *
 * @RestController = @Controller + @ResponseBody: return values are written as JSON.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/products
    @GetMapping
    public List<ProductResponse> list() {
        return service.findAll();
    }

    // GET /api/products/{id}   {id} is a path variable, parsed from the URL into a UUID
    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable UUID id) {
        return service.findById(id);
    }

    // POST /api/products   @RequestBody: JSON -> Java record. @Valid runs the validation rules.
    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
        ProductResponse created = service.create(request);
        // 201 Created + a Location header pointing at the new resource
        return ResponseEntity.created(URI.create("/api/products/" + created.id())).body(created);
    }
}
