package kz.kbtu.catalog;
import kz.kbtu.catalog.model.Product;
import kz.kbtu.catalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class DataLoader implements CommandLineRunner {
    private final ProductRepository repository;
    public DataLoader(ProductRepository repository) {
        this.repository = repository;
    }
    @Override
    public void run(String... args) {
        repository.saveAll(List.of(
                new Product("MacBook Air M3", "Laptops", 549990),
                new Product("iPhone 16", "Phones", 449990),
                new Product("AirPods Pro 2", "Audio", 109990),
                new Product("Logitech MX Master 3S", "Accessories", 49990)
        ));
    }
}
