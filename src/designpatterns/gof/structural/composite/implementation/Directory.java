package designpatterns.gof.structural.composite.implementation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Composite that aggregates files and other directories recursively. */
public final class Directory implements FileSystemNode {

    private final String name;
    private final List<FileSystemNode> children = new ArrayList<>();

    public Directory(String name) {
        this.name = Objects.requireNonNull(name);
        if (name.isBlank()) {
            throw new IllegalArgumentException("O nome do diretório é obrigatório.");
        }
    }

    public void add(FileSystemNode child) {
        children.add(Objects.requireNonNull(child));
    }

    public void remove(FileSystemNode child) {
        children.remove(child);
    }

    public List<FileSystemNode> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSizeBytes() {
        return children.stream().mapToLong(FileSystemNode::getSizeBytes).sum();
    }

    @Override
    public String print(String indentation) {
        StringBuilder tree = new StringBuilder(indentation).append("📁 ").append(name)
                .append(" (").append(getSizeBytes()).append(" bytes)");
        for (FileSystemNode child : children) {
            tree.append('\n').append(child.print(indentation + "  "));
        }
        return tree.toString();
    }
}
