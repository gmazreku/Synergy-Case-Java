package se.synergy.webbshop.service;

import se.synergy.webbshop.data.Store;
import se.synergy.webbshop.model.Cart;
import se.synergy.webbshop.model.CartItem;
import se.synergy.webbshop.model.Product;

import java.util.Optional;
import java.util.UUID;

public class CartService {
    private final Store store;

    public CartService(Store store) {
        this.store = store;
    }

    public Cart createCart() {
        Cart cart = new Cart();
        store.getCarts().add(cart);
        return cart;
    }

    public Optional<Cart> getCart(UUID cartId) {
        return store.getCarts().stream().filter(c -> c.getId().equals(cartId)).findFirst();
    }

    public Result<Cart> addItem(UUID cartId, int productId, int quantity) {
        Optional<Cart> maybeCart = getCart(cartId);
        if (maybeCart.isEmpty()) {
            return Result.fail("Varukorgen finns inte.");
        }
        Cart cart = maybeCart.get();

        if (cart.isCheckedOut()) {
            return Result.fail("Varukorgen är redan utcheckad.");
        }

        Optional<Product> product = store.getProducts().stream()
                .filter(p -> p.getId() == productId)
                .findFirst();
        if (product.isEmpty()) {
            return Result.fail("Produkten finns inte.");
        }

        if (quantity <= 0) {
            return Result.fail("Antal måste vara minst 1.");
        }

        cart.getItems().add(new CartItem(productId, quantity));
        return Result.ok(cart);
    }

    public Result<Cart> removeItem(UUID cartId, int productId) {
        Optional<Cart> maybeCart = getCart(cartId);
        if (maybeCart.isEmpty()) {
            return Result.fail("Varukorgen finns inte.");
        }
        Cart cart = maybeCart.get();
        cart.getItems().removeIf(i -> i.getProductId() == productId);
        return Result.ok(cart);
    }
}
