package se.synergy.webbshop.web;

import java.math.BigDecimal;

public final class Requests {
    private Requests() {}

    public record AddItemRequest(int productId, int quantity) {}

    public record UpdateProductRequest(BigDecimal price, int stock) {}

    public record ErrorResponse(String error) {}
}
