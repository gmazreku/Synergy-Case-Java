package se.synergy.webbshop.service;

import se.synergy.webbshop.data.Store;
import se.synergy.webbshop.model.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class OrderService {
    private final Store store;

    public OrderService(Store store) {
        this.store = store;
    }

    public Optional<Order> getOrder(int orderId) {
        return store.getOrders().stream().filter(o -> o.getId() == orderId).findFirst();
    }

    public Result<Order> checkout(UUID cartId) {
        Optional<Cart> maybeCart = store.getCarts().stream()
                .filter(c -> c.getId().equals(cartId))
                .findFirst();
        if (maybeCart.isEmpty()) {
            return Result.fail("Varukorgen finns inte.");
        }
        Cart cart = maybeCart.get();

        if (cart.isCheckedOut()) {
            return Result.fail("Varukorgen är redan utcheckad.");
        }

        if (cart.getItems().isEmpty()) {
            return Result.fail("Varukorgen är tom.");
        }

        /*
        // Kontrollera att allt finns i lager innan vi skapar ordern
        for (CartItem item : cart.getItems()) {
            Product product = findProduct(item.getProductId());
            if (item.getQuantity() > product.getStock()) {
                return Result.fail("Det finns bara " + product.getStock() + " st " + product.getName() + " i lager.");
            }
        }
        */
        // Använder Map för att räkna ihop totalen per produkt, eftersom samma produkt kan ligga på flera rader i varukorgen.
        Map<Integer, Integer> totalPerProduct = new HashMap<>();
        for (CartItem item: cart.getItems()){
            // Här hämtar vi antal räknade, defaulten ligger på 0 om den inte setts än
            int counted = totalPerProduct.getOrDefault(item.getProductId(), 0);
            // Lägger till radens antal och sparar den nya totalen
            totalPerProduct.put(item.getProductId(), counted + item.getQuantity());
        }

        // Jämför totalen per produkt med lagret innan vi skapar en order
        for (int productId : totalPerProduct.keySet()){
            Product product = findProduct(productId);
            int total = totalPerProduct.get(productId);
            // Stoppar checkout om varukorgen innehåller fler än det som finns på lager med en if-sats.
            if (total > product.getStock()){
                return Result.fail("Det finns bara " + product.getStock() + " st " + product.getName() + " i lager.");
            }
        }

        Order order = new Order(store.nextOrderId(), cart.getId());

        for (CartItem item : cart.getItems()) {
            Product product = findProduct(item.getProductId());
            product.setStock(product.getStock() - item.getQuantity());
            order.getLines().add(new OrderLine(product.getId(), product.getName(), product.getPrice(), item.getQuantity()));
        }

        BigDecimal subtotal = order.getLines().stream()
                .map(OrderLine::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setSubtotal(subtotal);

        // Räknar ut rabatten på varorna om varukorgen har en rabattkod
        BigDecimal discount = BigDecimal.ZERO;
        DiscountCode code = cart.getDiscountCode();
        if (code != null) {
            discount = subtotal.multiply(BigDecimal.valueOf(code.getPercent()))
                    .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
            order.setDiscountCode(code.getCode());
        }
        order.setDiscount(discount);

        // Fraktgränsen räknas på summan efter rabatt
        BigDecimal afterDiscount = subtotal.subtract(discount);
        order.setShipping(afterDiscount.compareTo(new BigDecimal("500")) >= 0 ? BigDecimal.ZERO : new BigDecimal("49"));
        order.setTotal(afterDiscount.add(order.getShipping()));

        cart.setCheckedOut(true);
        store.getOrders().add(order);

        return Result.ok(order);
    }

    private Product findProduct(int productId) {
        return store.getProducts().stream()
                .filter(p -> p.getId() == productId)
                .findFirst()
                .orElseThrow();
    }
}
