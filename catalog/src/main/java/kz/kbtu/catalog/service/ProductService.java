package kz.kbtu.catalog.service;
import kz.kbtu.catalog.model.Product;
import kz.kbtu.catalog.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }
    public List<Product> getAll() {
        return repository.findAll();
    }
    @Cacheable(value = "products", key = "#id")
    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product " + id + " not found"));
    }
    public Product create(Product product) {
        return repository.save(product);
    }

    @CacheEvict(value = "products", key = "#id")
    public Product update(Long id, Product data) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product " + id + " not found"));
        product.setName(data.getName());
        product.setCategory(data.getCategory());
        product.setPrice(data.getPrice());
        return repository.save(product);
    }

    @CacheEvict(value = "products", key = "#id")
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
