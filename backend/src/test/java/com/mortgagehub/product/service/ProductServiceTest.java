package com.mortgagehub.product.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.mortgagehub.product.dto.CreateProductRequest;
import com.mortgagehub.product.dto.ProductResponse;
import com.mortgagehub.product.entity.Product;
import com.mortgagehub.product.exception.DuplicateProductException;
import com.mortgagehub.product.exception.ProductNotFoundException;
import com.mortgagehub.product.repository.ProductRepository;

/**
 * A UNIT TEST: tests one class in isolation. No Spring, no database, runs in milliseconds.
 * The repository is a Mockito MOCK (a fake whose answers we script), so only the business
 * rules in ProductService are being tested.
 *
 * Pattern in every test: Arrange (set up the fakes), Act (call the method), Assert (check).
 */
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void create_savesTrimmedProduct_whenNameIsNew() {
        // Arrange
        when(repository.existsByname("Home Loan")).thenReturn(false);
        when(repository.save(any(Product.class))).thenAnswer(call -> call.getArgument(0));

        // Act
        ProductResponse response = service.create(new CreateProductRequest("  Home Loan  ", new BigDecimal("8.40")));

        // Assert
        assertEquals("Home Loan", response.name());
        assertEquals(new BigDecimal("8.40"), response.interestRate());
        assertTrue(response.active());
        verify(repository).save(any(Product.class));
    }

    @Test
    void create_throwsDuplicate_andNeverSaves_whenNameExists() {
        when(repository.existsByname("Home Loan")).thenReturn(true);

        assertThrows(DuplicateProductException.class,
                () -> service.create(new CreateProductRequest("Home Loan", new BigDecimal("8.40"))));

        verify(repository, never()).save(any(Product.class));
    }
    
    @Test
    void throw_exception_if_id_not_found() {
    	UUID id = UUID.randomUUID();
    	when(repository.findById(id)).thenReturn(Optional.empty());
    	assertThrows(ProductNotFoundException.class,
                () -> service.findById(id));
    	
    }
}
