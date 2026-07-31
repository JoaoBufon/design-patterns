package designpatterns.gof.behavioral.chainofresponsibility.implementation;

import java.util.Objects;

public final class SupportRequest {

    private final RequestLevel level;
    private final String description;

    public SupportRequest(RequestLevel level, String description) {
        this.level = Objects.requireNonNull(level);
        if (Objects.requireNonNull(description).isBlank()) {
            throw new IllegalArgumentException("A descrição é obrigatória.");
        }
        this.description = description;
    }

    public RequestLevel getLevel() {
        return level;
    }

    public String getDescription() {
        return description;
    }
}
