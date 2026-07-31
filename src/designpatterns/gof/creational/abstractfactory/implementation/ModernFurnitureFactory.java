package designpatterns.gof.creational.abstractfactory.implementation;

/** Produces only products belonging to the modern family. */
public final class ModernFurnitureFactory implements FurnitureFactory {

    @Override
    public Chair createChair() {
        return new ModernChair();
    }

    @Override
    public Table createTable() {
        return new ModernTable();
    }
}
