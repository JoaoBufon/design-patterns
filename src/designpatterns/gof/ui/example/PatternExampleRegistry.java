package designpatterns.gof.ui.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/** Maps catalog identifiers to interactive examples without coupling the menu to them. */
public final class PatternExampleRegistry {

    private final Map<String, Supplier<? extends PatternExample>> examples = new HashMap<>();

    public void register(String patternId, Supplier<? extends PatternExample> exampleFactory) {
        examples.put(Objects.requireNonNull(patternId), Objects.requireNonNull(exampleFactory));
    }

    public Optional<PatternExample> create(String patternId) {
        Supplier<? extends PatternExample> factory = examples.get(patternId);
        return factory == null ? Optional.empty() : Optional.of(factory.get());
    }
}
