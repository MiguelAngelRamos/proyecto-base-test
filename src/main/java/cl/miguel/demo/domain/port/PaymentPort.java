package cl.miguel.demo.domain.port;

public interface PaymentPort {
    PaymentResult charge(String orderId, int amount);

    record PaymentResult(boolean approved, String transactionId) {}
}
