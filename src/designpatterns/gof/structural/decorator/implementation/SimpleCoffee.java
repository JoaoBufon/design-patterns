package designpatterns.gof.structural.decorator.implementation;

/** Concrete component with no optional additions. */
public final class SimpleCoffee implements Beverage {

    @Override
    public String getDescription() {
        return "Café";
    }

    @Override
    public double getCost() {
        return 5.00;
    }
}
