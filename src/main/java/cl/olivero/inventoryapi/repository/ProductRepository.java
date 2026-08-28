package cl.olivero.inventoryapi.repository;

import cl.olivero.inventoryapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    Optional<Product> findBySku(String sku);
    List<Product> findByNameContainingIgnoreCase(String name);
}