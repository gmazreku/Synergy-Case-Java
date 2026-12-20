package se.synergy.webbshop.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Cart {
    private final UUID id = UUID.randomUUID();
    private final List<CartItem> items = new ArrayList<>();
    private boolean checkedOut;
    private DiscountCode discountCode;

    public UUID getId() { return id; }
    public List<CartItem> getItems() { return items; }
    public boolean isCheckedOut() { return checkedOut; }
    public void setCheckedOut(boolean checkedOut) { this.checkedOut = checkedOut; }

    public DiscountCode getDiscountCode() {
        return discountCode;
    }

    public void setDiscountCode(DiscountCode discountCode) {
        this.discountCode = discountCode;
    }
}
