package designpatterns.gof.ui;

/** Categories used by the original GoF catalog. */
public enum PatternCategory {

    CREATIONAL("Criacionais", "Criação flexível e controlada de objetos"),
    STRUCTURAL("Estruturais", "Composição de classes e objetos"),
    BEHAVIORAL("Comportamentais", "Comunicação e distribuição de responsabilidades");

    private final String displayName;
    private final String description;

    PatternCategory(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
