package se.synergy.webbshop.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {
    private final int id;
    private final UUID cartId;
    private final List<OrderLine> lines = new ArrayList<>();
    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal shipping = BigDecimal.ZERO;
    private String discountCode;
    private BigDecimal discount = BigDecimal.ZERO;
    private BigDecimal total = BigDecimal.ZERO;
    private final LocalDateTime createdAt = LocalDateTime.now();

    public Order(int id, UUID cartId) {
        this.id = id;
        this.cartId = cartId;
    }

    public int getId() { return id; }
    public UUID getCartId() { return cartId; }
    public List<OrderLine> getLines() { return lines; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    public BigDecimal getShipping() { return shipping; }
    public void setShipping(BigDecimal shipping) { this.shipping = shipping; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getDiscountCode(){
        return discountCode;
    }
    public void setDiscountCode(String discountCode){
        this.discountCode = discountCode;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }
}
