package designpatterns.gof.behavioral.visitor.implementation;

/** Concrete visitor that calculates area without adding methods to shapes. */
public final class AreaVisitor implements ShapeVisitor<Double> {

    @Override
    public Double visit(Circle circle) {
        return Math.PI * circle.getRadius() * circle.getRadius();
    }

    @Override
    public Double visit(Rectangle rectangle) {
        return rectangle.getWidth() * rectangle.getHeight();
    }
}
