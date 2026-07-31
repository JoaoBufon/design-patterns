package designpatterns.gof.structural.flyweight.implementation;

import java.util.HashMap;
import java.util.Map;

/** Flyweight factory that returns one shared type for each intrinsic-state key. */
public final class TreeTypeFactory {

    private final Map<String, TreeType> cache = new HashMap<>();

    public TreeType getTreeType(String species, String color, String texture) {
        String key = species + "|" + color + "|" + texture;
        return cache.computeIfAbsent(key, ignored -> new TreeType(species, color, texture));
    }

    public int getCachedTypeCount() {
        return cache.size();
    }
}
