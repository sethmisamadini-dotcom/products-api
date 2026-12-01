
package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    // Create a fake repository
    @Mock
    private ProductRepository repository;

    // Create the real service and inject the fake repository
    @InjectMocks
    private ProductService service;

    // Sample products
    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");


    // TEST 1: Return all products
    @Test
    void shouldReturnAllProducts() {

        // Arrange
        when(repository.findAll())
                .thenReturn(List.of(ebook, monitor));

        // Act
        List<Product> result = service.findAll();

        // Assert
        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }


    // TEST 2: Find product by ID
    @Test
    void shouldReturnProductById() {

        // Arrange
        when(repository.findById(1L))
                .thenReturn(Optional.of(ebook));

        // Act
        Product result = service.findById(1L);

        // Assert
        assertEquals("E-book", result.getName());
        assertEquals(1L, result.getId());
    }


    // TEST 3: Product not found
    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        // Arrange
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(
                ProductNotFoundException.class,
                () -> service.findById(99L)
        );
    }


    // TEST 4: Save a new product
    @Test
    void shouldSaveNewProduct() {

        // Arrange
        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        when(repository.save(notes)).thenReturn(notes);

        // Act
        Product result = service.addProduct(notes);

        // Assert
        verify(repository).save(notes);

        assertEquals("Course notes", result.getName());
    }


    // TEST 5: Delete an existing product
    @Test
    void shouldDeleteProductWhenFound() {

        // Arrange
        when(repository.findById(1L))
                .thenReturn(Optional.of(ebook));

        // Act
        service.deleteProduct(1L);

        // Assert
        verify(repository).delete(1L);
    }


    // TEST 6: Do not delete a missing product
    @Test
    void shouldNotDeleteWhenProductMissing() {

        // Arrange
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(
                ProductNotFoundException.class,
                () -> service.deleteProduct(99L)
        );

        // Verify that delete was never called
        verify(repository, never()).delete(any());
    }

}
