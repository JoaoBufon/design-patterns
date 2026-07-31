package designpatterns.gof.behavioral.strategy.implementation;

public final class StorePickup implements ShippingStrategy {

    @Override
    public double calculate(double weightKg) {
        return 0;
    }

    @Override
    public String getName() {
        return "Retirada na loja";
    }
}
