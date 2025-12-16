package cl.miguel.demo.infrastructure.payment;

import cl.miguel.demo.domain.port.PaymentPort;

import java.util.UUID;

public final class FakePaymentGateway implements PaymentPort {
    @Override
    public PaymentResult charge(String orderId, int amount) {
        return new PaymentResult(true, UUID.randomUUID().toString());
    }
}
