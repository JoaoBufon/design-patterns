package designpatterns.gof.ui;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import designpatterns.gof.behavioral.chainofresponsibility.example.ChainOfResponsibilityExample;
import designpatterns.gof.behavioral.command.example.CommandExample;
import designpatterns.gof.behavioral.interpreter.example.InterpreterExample;
import designpatterns.gof.behavioral.iterator.example.IteratorExample;
import designpatterns.gof.behavioral.mediator.example.MediatorExample;
import designpatterns.gof.behavioral.memento.example.MementoExample;
import designpatterns.gof.behavioral.observer.example.ObserverExample;
import designpatterns.gof.behavioral.state.example.StateExample;
import designpatterns.gof.behavioral.strategy.example.StrategyExample;
import designpatterns.gof.behavioral.templatemethod.example.TemplateMethodExample;
import designpatterns.gof.behavioral.visitor.example.VisitorExample;
import designpatterns.gof.creational.abstractfactory.example.AbstractFactoryExample;
import designpatterns.gof.creational.builder.example.BuilderExample;
import designpatterns.gof.creational.factorymethod.example.FactoryMethodExample;
import designpatterns.gof.creational.prototype.example.PrototypeExample;
import designpatterns.gof.creational.singleton.example.SingletonExample;
import designpatterns.gof.structural.adapter.example.AdapterExample;
import designpatterns.gof.structural.bridge.example.BridgeExample;
import designpatterns.gof.structural.composite.example.CompositeExample;
import designpatterns.gof.structural.decorator.example.DecoratorExample;
import designpatterns.gof.structural.facade.example.FacadeExample;
import designpatterns.gof.structural.flyweight.example.FlyweightExample;
import designpatterns.gof.structural.proxy.example.ProxyExample;
import designpatterns.gof.ui.example.PatternExampleRegistry;

/** Application entry point. */
public final class DesignPatternsApplication {

    private DesignPatternsApplication() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            useSystemLookAndFeel();
            PatternExampleRegistry examples = createExampleRegistry();
            new DesignPatternsFrame(examples).setVisible(true);
        });
    }

    private static PatternExampleRegistry createExampleRegistry() {
        PatternExampleRegistry registry = new PatternExampleRegistry();
        registry.register("abstractfactory", AbstractFactoryExample::new);
        registry.register("builder", BuilderExample::new);
        registry.register("factorymethod", FactoryMethodExample::new);
        registry.register("prototype", PrototypeExample::new);
        registry.register("singleton", SingletonExample::new);
        registry.register("adapter", AdapterExample::new);
        registry.register("bridge", BridgeExample::new);
        registry.register("composite", CompositeExample::new);
        registry.register("decorator", DecoratorExample::new);
        registry.register("facade", FacadeExample::new);
        registry.register("flyweight", FlyweightExample::new);
        registry.register("proxy", ProxyExample::new);
        registry.register("chainofresponsibility", ChainOfResponsibilityExample::new);
        registry.register("command", CommandExample::new);
        registry.register("interpreter", InterpreterExample::new);
        registry.register("iterator", IteratorExample::new);
        registry.register("mediator", MediatorExample::new);
        registry.register("memento", MementoExample::new);
        registry.register("observer", ObserverExample::new);
        registry.register("state", StateExample::new);
        registry.register("strategy", StrategyExample::new);
        registry.register("templatemethod", TemplateMethodExample::new);
        registry.register("visitor", VisitorExample::new);
        return registry;
    }

    private static void useSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException ignored) {
            // Swing's cross-platform look and feel remains available.
        }
    }
}
