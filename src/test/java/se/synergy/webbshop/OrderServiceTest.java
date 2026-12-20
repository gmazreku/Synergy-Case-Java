package se.synergy.webbshop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.synergy.webbshop.data.Store;
import se.synergy.webbshop.model.Cart;
import se.synergy.webbshop.model.Order;
import se.synergy.webbshop.service.CartService;
import se.synergy.webbshop.service.OrderService;
import se.synergy.webbshop.service.Result;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {
    private Store store;
    private CartService carts;
    private OrderService orders;

    @BeforeEach
    void setUp() {
        // Varje test får en egen, ny butik med samma exempeldata
        store = Store.withSampleData();
        carts = new CartService(store);
        orders = new OrderService(store);
    }

    private int stockOf(int productId) {
        return store.getProducts().stream().filter(p -> p.getId() == productId).findFirst().orElseThrow().getStock();
    }

    @Test
    void checkout_whenItemsAreInStock_createsOrderAndReducesStock() {
        Cart cart = carts.createCart();
        carts.addItem(cart.getId(), 2, 3); // USB-C-laddare, 40 i lager

        Result<Order> result = orders.checkout(cart.getId());

        assertTrue(result.success());
        assertEquals(0, new BigDecimal("747").compareTo(result.value().getSubtotal()));
        assertEquals(37, stockOf(2));
    }

    @Test
    void checkout_whenSameProductAddedInSeveralLines_andTotalExceedsStock_fails() {
        Cart cart = carts.createCart();
        // Hörlurar, 2 i lager. Läggs till i två omgångar, totalt 3 st.
        carts.addItem(cart.getId(), 1, 1);
        carts.addItem(cart.getId(), 1, 2);

        Result<Order> result = orders.checkout(cart.getId());

        // Checkouten ska misslyckas och lagret ska vara orört
        assertFalse(result.success());
        assertEquals(2, stockOf(1));
    }

    @Test
    void checkout_whenQuantityIsMoreThanStock_fails() {
        Cart cart = carts.createCart();
        carts.addItem(cart.getId(), 1, 3); // Hörlurar, 2 i lager

        Result<Order> result = orders.checkout(cart.getId());

        assertFalse(result.success());
        assertEquals(2, stockOf(1));
    }

    @Test
    void checkout_whenSubtotalIsBelow500_addsShipping() {
        Cart cart = carts.createCart();
        carts.addItem(cart.getId(), 3, 1); // Mobilskal, 149 kr

        Result<Order> result = orders.checkout(cart.getId());

        assertEquals(0, new BigDecimal("49").compareTo(result.value().getShipping()));
        assertEquals(0, new BigDecimal("198").compareTo(result.value().getTotal()));
    }
}
