package kz.kbtu.catalog.repository;
import kz.kbtu.catalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product, Long> {
}
