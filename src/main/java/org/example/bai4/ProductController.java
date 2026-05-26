package org.example.bai4;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
    private static final List<Product> products = new ArrayList<>(List.of(
            new Product(1L, "Laptop",  999.99, 10),
            new Product(2L, "Monitor", 299.99, 25)
    ));

    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable long productId,
                                                 @RequestBody ProductRequest request) {
        Optional<Product> existing = products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst();

        if (existing.isPresent()) {
            Product product = existing.get();
            product.setName(request.getName());
            product.setPrice(request.getPrice());
            product.setStock(request.getStock());
            return ResponseEntity.ok(product);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable long productId) {
        Optional<Product> existing = products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst();

        if (existing.isPresent()) {
            products.remove(existing.get());
            return ResponseEntity.ok("Product " + productId + " deleted successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product " + productId + " not found");
    }
}
