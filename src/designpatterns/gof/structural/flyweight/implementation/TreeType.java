package designpatterns.gof.structural.flyweight.implementation;

import java.util.Objects;

/** Flyweight containing intrinsic, immutable tree data. */
public final class TreeType {

    private final String species;
    private final String color;
    private final String texture;

    TreeType(String species, String color, String texture) {
        this.species = Objects.requireNonNull(species);
        this.color = Objects.requireNonNull(color);
        this.texture = Objects.requireNonNull(texture);
    }

    public String getSpecies() {
        return species;
    }

    public String render(int x, int y) {
        return species + " em (" + x + ", " + y + "), cor " + color + ", textura " + texture;
    }
}
