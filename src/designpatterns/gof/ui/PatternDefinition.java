package designpatterns.gof.ui;

import java.util.Objects;

/** Immutable navigation metadata for one design pattern. */
public final class PatternDefinition {

    private final String id;
    private final String displayName;
    private final PatternCategory category;
    private final String documentationPath;
    private final String implementationPackage;

    public PatternDefinition(String id, String displayName, PatternCategory category,
            String documentationPath, String implementationPackage) {
        this.id = Objects.requireNonNull(id);
        this.displayName = Objects.requireNonNull(displayName);
        this.category = Objects.requireNonNull(category);
        this.documentationPath = Objects.requireNonNull(documentationPath);
        this.implementationPackage = Objects.requireNonNull(implementationPackage);
    }

    public String getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public PatternCategory getCategory() {
        return category;
    }

    public String getDocumentationPath() {
        return documentationPath;
    }

    public String getImplementationPackage() {
        return implementationPackage;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
