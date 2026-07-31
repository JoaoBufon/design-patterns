package designpatterns.gof.structural.adapter.implementation;

/** Target interface expected by the checkout client. */
public interface PaymentProcessor {

    String processPayment(double amount);
}
