package se.synergy.webbshop.model;

import java.math.BigDecimal;

public record OrderLine(int productId, String productName, BigDecimal unitPrice, int quantity) {

    public BigDecimal lineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
