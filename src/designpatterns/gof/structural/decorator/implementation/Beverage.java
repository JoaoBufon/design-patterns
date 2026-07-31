package designpatterns.gof.structural.decorator.implementation;

/** Component decorated by optional beverage ingredients. */
public interface Beverage {

    String getDescription();

    double getCost();
}
