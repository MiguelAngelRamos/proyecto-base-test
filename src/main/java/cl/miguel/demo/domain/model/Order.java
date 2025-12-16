package cl.miguel.demo.domain.model;

import java.util.Objects;

public final class Order {
    private final String orderId;
    private final String sku;
    private final int quantity;
    private final int totalAmount;

    public Order(String orderId, String sku, int quantity, int totalAmount) {
        this.orderId = require(orderId, "orderId");
        this.sku = require(sku, "sku");
        if (quantity <= 0) throw new IllegalArgumentException("quantity > 0");
        if (totalAmount <= 0) throw new IllegalArgumentException("totalAmount > 0");
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    public String getOrderId() { return orderId; }
    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public int getTotalAmount() { return totalAmount; }

    private static String require(String v, String name) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException(name + " inválido");
        return v;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order other)) return false;
        return Objects.equals(orderId, other.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }
}
