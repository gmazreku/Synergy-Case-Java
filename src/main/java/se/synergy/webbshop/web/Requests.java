package se.synergy.webbshop.web;

import java.math.BigDecimal;

public final class Requests {
    private Requests() {}

    public record AddItemRequest(int productId, int quantity) {}

    public record ApplyDiscountRequest(String code) {} // Request för rabattkoden är tillagd med String code

    public record UpdateProductRequest(BigDecimal price, int stock) {}

    public record ErrorResponse(String error) {}
}
