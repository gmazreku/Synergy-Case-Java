package se.synergy.webbshop.data;

import se.synergy.webbshop.model.Cart;
import se.synergy.webbshop.model.DiscountCode;
import se.synergy.webbshop.model.Order;
import se.synergy.webbshop.model.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Enkel lagring i minnet. I riktig drift skulle det här vara en databas,
// men för det här projektet räcker det. Allt nollställs när appen startas om.
public class Store {
    private final List<Product> products = new ArrayList<>();
    private final List<Cart> carts = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private final List<DiscountCode> codes = new ArrayList<>(); // Lägger till en ny lista med discountcode-klassen för rabattkoderna
    private int nextOrderId = 1000;

    public List<Product> getProducts() { return products; }
    public List<Cart> getCarts() { return carts; }
    public List<Order> getOrders() { return orders; }
    public List<DiscountCode> getCodes() {return codes;}

    public int nextOrderId() {
        return nextOrderId++;
    }

    public static Store withSampleData() {
        Store store = new Store();
        store.products.add(new Product(1, "Trådlösa hörlurar", new BigDecimal("899"), 2));
        store.products.add(new Product(2, "USB-C-laddare 30W", new BigDecimal("249"), 40));
        store.products.add(new Product(3, "Mobilskal, svart", new BigDecimal("149"), 25));
        store.products.add(new Product(4, "Powerbank 10 000 mAh", new BigDecimal("399"), 8));
        store.codes.add(new DiscountCode("JUL20", 20));
        store.codes.add(new DiscountCode("JUL40", 40));
        return store;
    }
}
