package designpatterns.gof.structural.composite.implementation;

import java.util.Objects;

/** Leaf in the file-system tree. */
public final class FileItem implements FileSystemNode {

    private final String name;
    private final long sizeBytes;

    public FileItem(String name, long sizeBytes) {
        if (sizeBytes < 0) {
            throw new IllegalArgumentException("O tamanho não pode ser negativo.");
        }
        this.name = Objects.requireNonNull(name);
        if (name.isBlank()) {
            throw new IllegalArgumentException("O nome do arquivo é obrigatório.");
        }
        this.sizeBytes = sizeBytes;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSizeBytes() {
        return sizeBytes;
    }

    @Override
    public String print(String indentation) {
        return indentation + "📄 " + name + " (" + sizeBytes + " bytes)";
    }
}
