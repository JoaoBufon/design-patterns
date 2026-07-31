package designpatterns.gof.structural.flyweight.implementation;

import java.util.Objects;

/** Context containing only the extrinsic state of one tree occurrence. */
public final class PlantedTree {

    private final int x;
    private final int y;
    private final TreeType type;

    public PlantedTree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = Objects.requireNonNull(type);
    }

    public TreeType getType() {
        return type;
    }

    public String render() {
        return type.render(x, y);
    }
}
