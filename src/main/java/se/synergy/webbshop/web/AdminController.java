package se.synergy.webbshop.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.synergy.webbshop.data.Store;
import se.synergy.webbshop.model.Product;

// TODO: lägg till inloggning innan vi går live
@RestController
@RequestMapping("/admin/products")
public class AdminController {
    private final Store store;

    public AdminController(Store store) {
        this.store = store;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable int id, @RequestBody Requests.UpdateProductRequest request) {
        return store.getProducts().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .map(p -> {
                    p.setPrice(request.price());
                    p.setStock(request.stock());
                    return ResponseEntity.ok(p);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
