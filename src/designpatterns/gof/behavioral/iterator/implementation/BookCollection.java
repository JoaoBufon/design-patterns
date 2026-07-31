package designpatterns.gof.behavioral.iterator.implementation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/** Aggregate whose internal list is hidden from clients. */
public final class BookCollection implements Iterable<Book> {

    private final List<Book> books = new ArrayList<>();

    public void add(Book book) {
        books.add(Objects.requireNonNull(book));
    }

    public int size() {
        return books.size();
    }

    @Override
    public Iterator<Book> iterator() {
        return new BookIterator(new ArrayList<>(books));
    }
}
