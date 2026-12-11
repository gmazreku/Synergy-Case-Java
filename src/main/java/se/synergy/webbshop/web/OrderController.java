package se.synergy.webbshop.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.synergy.webbshop.model.Order;
import se.synergy.webbshop.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orders;

    public OrderController(OrderService orders) {
        this.orders = orders;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> get(@PathVariable int id) {
        return orders.getOrder(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
