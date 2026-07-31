package designpatterns.gof.structural.decorator.implementation;

import java.util.Objects;

/** Base decorator that keeps the same contract and delegates to another beverage. */
public abstract class BeverageDecorator implements Beverage {

    protected final Beverage beverage;

    protected BeverageDecorator(Beverage beverage) {
        this.beverage = Objects.requireNonNull(beverage);
    }
}
