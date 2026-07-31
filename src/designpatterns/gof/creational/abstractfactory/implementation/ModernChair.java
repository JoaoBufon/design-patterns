package designpatterns.gof.creational.abstractfactory.implementation;

public final class ModernChair implements Chair {

    @Override
    public String getDescription() {
        return "Cadeira moderna de linhas retas, feita de metal e couro.";
    }

    @Override
    public String sitOn() {
        return "A cadeira moderna oferece um assento firme e ergonômico.";
    }
}
