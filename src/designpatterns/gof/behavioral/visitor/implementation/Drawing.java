package designpatterns.gof.behavioral.visitor.implementation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/** Object structure that applies visitors to heterogeneous elements. */
public final class Drawing {

    private final List<Shape> shapes = new ArrayList<>();

    public void add(Shape shape) {
        shapes.add(Objects.requireNonNull(shape));
    }

    public List<Shape> getShapes() {
        return Collections.unmodifiableList(shapes);
    }

    public <T> List<T> acceptAll(ShapeVisitor<T> visitor) {
        return shapes.stream().map(shape -> shape.accept(visitor)).collect(Collectors.toList());
    }
}
