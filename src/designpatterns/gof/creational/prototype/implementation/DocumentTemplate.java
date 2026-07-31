package designpatterns.gof.creational.prototype.implementation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Mutable document whose copy owns an independent list of sections. */
public final class DocumentTemplate implements Prototype<DocumentTemplate> {

    private String title;
    private final List<String> sections;

    public DocumentTemplate(String title, List<String> sections) {
        this.title = Objects.requireNonNull(title);
        this.sections = new ArrayList<>(Objects.requireNonNull(sections));
    }

    private DocumentTemplate(DocumentTemplate source) {
        this.title = source.title;
        this.sections = new ArrayList<>(source.sections);
    }

    @Override
    public DocumentTemplate copy() {
        return new DocumentTemplate(this);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }
        this.title = title;
    }

    public List<String> getSections() {
        return Collections.unmodifiableList(sections);
    }

    public void addSection(String section) {
        if (section == null || section.isBlank()) {
            throw new IllegalArgumentException("A seção não pode estar vazia.");
        }
        sections.add(section);
    }

    @Override
    public String toString() {
        return title + "\n  • " + String.join("\n  • ", sections);
    }
}
