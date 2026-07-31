package designpatterns.gof.creational.prototype.implementation;

/** Contract for objects capable of copying themselves. */
public interface Prototype<T> {

    T copy();
}
