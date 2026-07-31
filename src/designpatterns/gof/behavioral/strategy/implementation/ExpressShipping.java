package designpatterns.gof.behavioral.strategy.implementation;

public final class ExpressShipping implements ShippingStrategy {

    @Override
    public double calculate(double weightKg) {
        return 15.0 + weightKg * 4.5;
    }

    @Override
    public String getName() {
        return "Entrega expressa";
    }
}
