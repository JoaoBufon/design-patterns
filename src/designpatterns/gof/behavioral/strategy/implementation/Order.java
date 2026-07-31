package designpatterns.gof.behavioral.strategy.implementation;

import java.util.Objects;

/** Context whose shipping algorithm can be replaced at runtime. */
public final class Order {

    private final double weightKg;
    private ShippingStrategy shippingStrategy;

    public Order(double weightKg, ShippingStrategy shippingStrategy) {
        if (!Double.isFinite(weightKg) || weightKg <= 0) {
            throw new IllegalArgumentException("O peso deve ser positivo.");
        }
        this.weightKg = weightKg;
        this.shippingStrategy = Objects.requireNonNull(shippingStrategy);
    }

    public void setShippingStrategy(ShippingStrategy shippingStrategy) {
        this.shippingStrategy = Objects.requireNonNull(shippingStrategy);
    }

    public double calculateShipping() {
        return shippingStrategy.calculate(weightKg);
    }

    public String getStrategyName() {
        return shippingStrategy.getName();
    }
}
