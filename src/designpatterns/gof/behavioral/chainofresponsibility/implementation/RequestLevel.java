package designpatterns.gof.behavioral.chainofresponsibility.implementation;

public enum RequestLevel {
    BASIC("Básico"), TECHNICAL("Técnico"), CRITICAL("Crítico");

    private final String displayName;

    RequestLevel(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
