package kz.kbtu.practice5.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ProductService {

    private final Map<Long, String> products = Map.of(
            1L, "Laptop",
            2L, "Phone",
            3L, "Headphones"
    );

    @Cacheable("products")
    public String getProductById(Long id) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return products.getOrDefault(id, "Not found");
    }

    public Map<Long, String> getAllProducts() {
        return products;
    }
}
