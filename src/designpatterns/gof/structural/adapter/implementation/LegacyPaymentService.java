package designpatterns.gof.structural.adapter.implementation;

/** Existing service whose API uses cents and cannot be changed. */
public final class LegacyPaymentService {

    public String executeTransaction(int amountInCents) {
        if (amountInCents <= 0) {
            throw new IllegalArgumentException("O valor em centavos deve ser positivo.");
        }
        return "Transação legada aprovada: " + amountInCents + " centavos.";
    }
}
