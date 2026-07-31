package designpatterns.gof.structural.proxy.implementation;

import java.util.Objects;

/** Virtual proxy that creates the real image only on the first display request. */
public final class ImageProxy implements Image {

    private final String fileName;
    private RealImage realImage;

    public ImageProxy(String fileName) {
        if (Objects.requireNonNull(fileName).isBlank()) {
            throw new IllegalArgumentException("O nome do arquivo é obrigatório.");
        }
        this.fileName = fileName;
    }

    @Override
    public String display() {
        boolean firstAccess = realImage == null;
        if (firstAccess) {
            realImage = new RealImage(fileName);
        }
        String access = firstAccess ? "Carregando do disco pela primeira vez..."
                : "Reutilizando a imagem já carregada...";
        return access + "\n" + realImage.display();
    }

    public boolean isLoaded() {
        return realImage != null;
    }
}
