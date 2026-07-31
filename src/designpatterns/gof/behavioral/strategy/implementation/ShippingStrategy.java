package designpatterns.gof.behavioral.strategy.implementation;

/** Interchangeable shipping cost algorithm. */
public interface ShippingStrategy {

    double calculate(double weightKg);

    String getName();
}
