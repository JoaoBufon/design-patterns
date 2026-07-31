package designpatterns.gof.behavioral.visitor.implementation;

/** Element that supports double dispatch through a visitor. */
public interface Shape {

    <T> T accept(ShapeVisitor<T> visitor);
}
