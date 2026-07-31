package designpatterns.gof.behavioral.strategy.implementation;

public final class StandardShipping implements ShippingStrategy {

    @Override
    public double calculate(double weightKg) {
        return 8.0 + weightKg * 2.0;
    }

    @Override
    public String getName() {
        return "Entrega padrão";
    }
}
