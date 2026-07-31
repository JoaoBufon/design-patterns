package designpatterns.gof.behavioral.iterator.implementation;

import java.util.Objects;

public final class Book {

    private final String title;
    private final String author;

    public Book(String title, String author) {
        if (Objects.requireNonNull(title).isBlank() || Objects.requireNonNull(author).isBlank()) {
            throw new IllegalArgumentException("Título e autor são obrigatórios.");
        }
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return title + " — " + author;
    }
}
