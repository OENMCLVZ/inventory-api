package cl.olivero.inventoryapi.controller;

import cl.olivero.inventoryapi.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import cl.olivero.inventoryapi.repository.ProductRepository;
import java.util.Optional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id) {

        Optional<Product> foundProduct = productRepository.findById(id);

        if (foundProduct.isPresent()) {
            return ResponseEntity.ok(foundProduct.get());
        }

        return ResponseEntity.notFound().build();


    }

    @GetMapping("/sku/{sku}")
    public ResponseEntity<Product> getProductBySku(@PathVariable String sku) {

        Optional<Product> foundProduct = productRepository.findBySku(sku);

        if (foundProduct.isPresent()) {
            return ResponseEntity.ok(foundProduct.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/name/{name}")
    public List<Product> getProductsByName(@PathVariable String name) {

        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @GetMapping
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/stock-total")
    public int getTotalStock() {

        List<Product> products = productRepository.findAll();

        int totalStock = 0;

        for (Product currentProduct : products) {
            totalStock = totalStock + currentProduct.getStock();
        }

        return totalStock;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@Valid @RequestBody Product product) {
        productRepository.save(product);
        return product;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable int id,
            @Valid @RequestBody Product updatedProduct) {

        Optional<Product> foundProduct = productRepository.findById(id);

        if (foundProduct.isPresent()) {

            Product currentProduct = foundProduct.get();

            currentProduct.setSku(updatedProduct.getSku());
            currentProduct.setName(updatedProduct.getName());
            currentProduct.setPrice(updatedProduct.getPrice());
            currentProduct.setStock(updatedProduct.getStock());

            productRepository.save(currentProduct);

            return ResponseEntity.ok(currentProduct);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {

        Optional<Product> foundProduct = productRepository.findById(id);

        if (foundProduct.isPresent()) {
            productRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

}
