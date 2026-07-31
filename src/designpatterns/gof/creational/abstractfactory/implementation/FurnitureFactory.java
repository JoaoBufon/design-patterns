package designpatterns.gof.creational.abstractfactory.implementation;

/** Abstract factory capable of producing a compatible family of furniture. */
public interface FurnitureFactory {

    Chair createChair();

    Table createTable();
}
