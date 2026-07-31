package designpatterns.gof.behavioral.memento.implementation;

import java.util.Objects;

/** Originator that creates and restores opaque snapshots of its content. */
public final class TextDocument {

    private String content = "";

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = Objects.requireNonNull(content);
    }

    public Memento createMemento() {
        return new Memento(content);
    }

    public void restore(Memento memento) {
        content = Objects.requireNonNull(memento).content;
    }

    /** Opaque memento: only TextDocument can read its stored state. */
    public static final class Memento {
        private final String content;

        private Memento(String content) {
            this.content = content;
        }
    }
}
