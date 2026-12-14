package com.example.productapi;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
    }

    public Product update(Long id, Product data) {
        Product product = findById(id);
        product.setName(data.getName());
        product.setPrice(data.getPrice());
        product.setQuantity(data.getQuantity());
        return repository.save(product);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
