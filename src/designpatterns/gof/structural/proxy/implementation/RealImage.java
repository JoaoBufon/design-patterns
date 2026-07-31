package designpatterns.gof.structural.proxy.implementation;

import java.util.Objects;

/** Real subject whose construction represents an expensive disk load. */
public final class RealImage implements Image {

    private final String fileName;

    public RealImage(String fileName) {
        this.fileName = Objects.requireNonNull(fileName);
    }

    @Override
    public String display() {
        return "Exibindo a imagem \"" + fileName + "\".";
    }
}
