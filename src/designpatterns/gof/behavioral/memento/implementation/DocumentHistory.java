package designpatterns.gof.behavioral.memento.implementation;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Caretaker that stores snapshots without inspecting their state. */
public final class DocumentHistory {

    private final Deque<TextDocument.Memento> history = new ArrayDeque<>();

    public void save(TextDocument document) {
        history.push(Objects.requireNonNull(document).createMemento());
    }

    public boolean restoreLast(TextDocument document) {
        if (history.isEmpty()) {
            return false;
        }
        document.restore(history.pop());
        return true;
    }

    public int size() {
        return history.size();
    }
}
