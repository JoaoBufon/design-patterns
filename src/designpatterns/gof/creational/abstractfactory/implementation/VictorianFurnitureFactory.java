package designpatterns.gof.creational.abstractfactory.implementation;

/** Produces only products belonging to the Victorian family. */
public final class VictorianFurnitureFactory implements FurnitureFactory {

    @Override
    public Chair createChair() {
        return new VictorianChair();
    }

    @Override
    public Table createTable() {
        return new VictorianTable();
    }
}
