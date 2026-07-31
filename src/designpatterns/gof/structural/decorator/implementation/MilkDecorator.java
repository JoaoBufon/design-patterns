package designpatterns.gof.structural.decorator.implementation;

public final class MilkDecorator extends BeverageDecorator {

    public MilkDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + leite";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 1.50;
    }
}
