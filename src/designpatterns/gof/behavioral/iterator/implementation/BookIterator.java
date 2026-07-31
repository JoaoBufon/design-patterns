package designpatterns.gof.behavioral.iterator.implementation;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** Concrete iterator that owns the traversal position. */
public final class BookIterator implements Iterator<Book> {

    private final List<Book> snapshot;
    private int position;

    BookIterator(List<Book> snapshot) {
        this.snapshot = snapshot;
    }

    @Override
    public boolean hasNext() {
        return position < snapshot.size();
    }

    @Override
    public Book next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return snapshot.get(position++);
    }
}
