package designpatterns.gof.creational.abstractfactory.implementation;

/** Abstract product representing a table in a furniture family. */
public interface Table {

    String getDescription();

    String placeItem(String item);
}
