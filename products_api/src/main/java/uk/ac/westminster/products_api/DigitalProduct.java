
package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repository;

    // Constructor injection
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Get all products
    public List<Product> findAll() {
        return repository.findAll();
    }

    // Get all products (for existing controller)
    public List<Product> getAllProducts() {
        return findAll();
    }

    // Add a new product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Find product by ID
    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Get product by ID (for existing controller)
    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    // Delete a product
    public void deleteProduct(Long id) {
        findById(id);
        repository.delete(id);
    }

    // Search products by name
    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .collect(Collectors.toList());
    }

    // Get all product summaries
    public List<String> getAllSummaries() {
        return repository.findAll().stream()
                .map(Product::getSummary)
                .collect(Collectors.toList());
    }
}
