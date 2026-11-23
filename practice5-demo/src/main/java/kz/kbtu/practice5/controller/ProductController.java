package kz.kbtu.practice5.controller;

import kz.kbtu.practice5.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Map<Long, String> getAll() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
}
