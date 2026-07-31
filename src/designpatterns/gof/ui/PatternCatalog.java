package designpatterns.gof.ui;

import static designpatterns.gof.ui.PatternCategory.BEHAVIORAL;
import static designpatterns.gof.ui.PatternCategory.CREATIONAL;
import static designpatterns.gof.ui.PatternCategory.STRUCTURAL;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Single source of truth for the 23 entries displayed by the application. */
public final class PatternCatalog {

    private static final String BASE_PACKAGE = "designpatterns.gof.";

    private static final List<PatternDefinition> PATTERNS = Collections.unmodifiableList(Arrays.asList(
            pattern("abstractfactory", "Abstract Factory", CREATIONAL, "abstract-factory"),
            pattern("builder", "Builder", CREATIONAL, "builder"),
            pattern("factorymethod", "Factory Method", CREATIONAL, "factory-method"),
            pattern("prototype", "Prototype", CREATIONAL, "prototype"),
            pattern("singleton", "Singleton", CREATIONAL, "singleton"),

            pattern("adapter", "Adapter", STRUCTURAL, "adapter"),
            pattern("bridge", "Bridge", STRUCTURAL, "bridge"),
            pattern("composite", "Composite", STRUCTURAL, "composite"),
            pattern("decorator", "Decorator", STRUCTURAL, "decorator"),
            pattern("facade", "Facade", STRUCTURAL, "facade"),
            pattern("flyweight", "Flyweight", STRUCTURAL, "flyweight"),
            pattern("proxy", "Proxy", STRUCTURAL, "proxy"),

            pattern("chainofresponsibility", "Chain of Responsibility", BEHAVIORAL,
                    "chain-of-responsibility"),
            pattern("command", "Command", BEHAVIORAL, "command"),
            pattern("interpreter", "Interpreter", BEHAVIORAL, "interpreter"),
            pattern("iterator", "Iterator", BEHAVIORAL, "iterator"),
            pattern("mediator", "Mediator", BEHAVIORAL, "mediator"),
            pattern("memento", "Memento", BEHAVIORAL, "memento"),
            pattern("observer", "Observer", BEHAVIORAL, "observer"),
            pattern("state", "State", BEHAVIORAL, "state"),
            pattern("strategy", "Strategy", BEHAVIORAL, "strategy"),
            pattern("templatemethod", "Template Method", BEHAVIORAL, "template-method"),
            pattern("visitor", "Visitor", BEHAVIORAL, "visitor")));

    private PatternCatalog() {
    }

    public static List<PatternDefinition> getAll() {
        return PATTERNS;
    }

    private static PatternDefinition pattern(String id, String name, PatternCategory category,
            String documentName) {
        String categoryPackage = category.name().toLowerCase();
        String documentation = "docs/" + categoryPackage + "/" + documentName + ".md";
        String implementation = BASE_PACKAGE + categoryPackage + "." + id + ".implementation";
        return new PatternDefinition(id, name, category, documentation, implementation);
    }
}
