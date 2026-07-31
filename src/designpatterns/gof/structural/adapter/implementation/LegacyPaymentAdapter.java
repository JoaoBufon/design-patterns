package designpatterns.gof.structural.adapter.implementation;

import java.util.Objects;

/** Object adapter that converts decimal currency values to the legacy contract. */
public final class LegacyPaymentAdapter implements PaymentProcessor {

    private final LegacyPaymentService adaptee;

    public LegacyPaymentAdapter(LegacyPaymentService adaptee) {
        this.adaptee = Objects.requireNonNull(adaptee);
    }

    @Override
    public String processPayment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser positivo.");
        }
        int amountInCents = Math.toIntExact(Math.round(amount * 100));
        return adaptee.executeTransaction(amountInCents);
    }
}
