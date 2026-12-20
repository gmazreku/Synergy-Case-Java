package se.synergy.webbshop.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.synergy.webbshop.model.Cart;
import se.synergy.webbshop.model.Order;
import se.synergy.webbshop.service.CartService;
import se.synergy.webbshop.service.OrderService;
import se.synergy.webbshop.service.Result;

import java.util.UUID;

@RestController
@RequestMapping("/carts")
public class CartController {
    private final CartService carts;
    private final OrderService orders;

    public CartController(CartService carts, OrderService orders) {
        this.carts = carts;
        this.orders = orders;
    }

    @PostMapping
    public ResponseEntity<Cart> create() {
        return ResponseEntity.status(HttpStatus.CREATED).body(carts.createCart());
    }

    @GetMapping("/{cartId}")
    public ResponseEntity<Cart> get(@PathVariable UUID cartId) {
        return carts.getCart(cartId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{cartId}/items")
    public ResponseEntity<?> addItem(@PathVariable UUID cartId, @RequestBody Requests.AddItemRequest request) {
        Result<Cart> result = carts.addItem(cartId, request.productId(), request.quantity());
        return result.success()
                ? ResponseEntity.ok(result.value())
                : ResponseEntity.badRequest().body(new Requests.ErrorResponse(result.error()));
    }

    @DeleteMapping("/{cartId}/items/{productId}")
    public ResponseEntity<?> removeItem(@PathVariable UUID cartId, @PathVariable int productId) {
        Result<Cart> result = carts.removeItem(cartId, productId);
        return result.success()
                ? ResponseEntity.ok(result.value())
                : ResponseEntity.badRequest().body(new Requests.ErrorResponse(result.error()));
    }

    @PostMapping("/{cartId}/checkout")
    public ResponseEntity<?> checkout(@PathVariable UUID cartId) {
        Result<Order> result = orders.checkout(cartId);
        return result.success()
                ? ResponseEntity.status(HttpStatus.CREATED).body(result.value())
                : ResponseEntity.badRequest().body(new Requests.ErrorResponse(result.error()));
    }
    @PostMapping("/{cartId}/discount")
    public ResponseEntity<?> applyDiscount(@PathVariable UUID cartId, @RequestBody Requests.ApplyDiscountRequest request){
        Result<Cart> result = carts.applyDiscount(cartId, request.code());
        return result.success()
                ? ResponseEntity.ok(result.value())
                : ResponseEntity.badRequest().body(new Requests.ErrorResponse(result.error()));
    }
}
