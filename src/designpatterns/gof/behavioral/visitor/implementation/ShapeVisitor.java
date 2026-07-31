package designpatterns.gof.behavioral.visitor.implementation;

/** Visitor declares one overload for every concrete element type. */
public interface ShapeVisitor<T> {

    T visit(Circle circle);

    T visit(Rectangle rectangle);
}
