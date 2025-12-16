package cl.miguel.demo.application.service;

import cl.miguel.demo.domain.model.Order;
import cl.miguel.demo.domain.port.InventoryPort;
import cl.miguel.demo.domain.port.PaymentPort;

import java.util.Objects;

public final class OrderService {

    private final InventoryPort inventoryPort;
    private final PaymentPort paymentPort;

    public OrderService(InventoryPort inventoryPort, PaymentPort paymentPort) {
        this.inventoryPort = Objects.requireNonNull(inventoryPort);
        this.paymentPort = Objects.requireNonNull(paymentPort);
    }

    public PlaceOrderResult placeOrder(Order order) {
        Objects.requireNonNull(order);

        if (!inventoryPort.hasStock(order.getSku(), order.getQuantity())) {
            return PlaceOrderResult.rejected("SIN_STOCK");
        }

        PaymentPort.PaymentResult payment =
                paymentPort.charge(order.getOrderId(), order.getTotalAmount());

        if (!payment.approved()) {
            return PlaceOrderResult.rejected("PAGO_RECHAZADO");
        }

        inventoryPort.decreaseStock(order.getSku(), order.getQuantity());
        return PlaceOrderResult.approved(payment.transactionId());
    }

    public record PlaceOrderResult(boolean success, String code, String transactionId) {
        public static PlaceOrderResult approved(String tx) {
            return new PlaceOrderResult(true, "OK", tx);
        }
        public static PlaceOrderResult rejected(String code) {
            return new PlaceOrderResult(false, code, null);
        }
    }
}
