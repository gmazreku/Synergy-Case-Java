package se.synergy.webbshop.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.synergy.webbshop.data.Store;
import se.synergy.webbshop.model.Product;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final Store store;

    public ProductController(Store store) {
        this.store = store;
    }

    @GetMapping
    public List<Product> all() {
        return store.getProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> one(@PathVariable int id) {
        return store.getProducts().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
