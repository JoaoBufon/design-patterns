package designpatterns.gof.behavioral.visitor.implementation;

/** Concrete visitor that exports each shape to a textual representation. */
public final class ExportVisitor implements ShapeVisitor<String> {

    @Override
    public String visit(Circle circle) {
        return String.format("CIRCLE radius=%.1f", circle.getRadius());
    }

    @Override
    public String visit(Rectangle rectangle) {
        return String.format("RECTANGLE width=%.1f height=%.1f",
                rectangle.getWidth(), rectangle.getHeight());
    }
}
