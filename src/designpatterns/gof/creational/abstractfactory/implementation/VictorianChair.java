package designpatterns.gof.creational.abstractfactory.implementation;

public final class VictorianChair implements Chair {

    @Override
    public String getDescription() {
        return "Cadeira vitoriana de madeira entalhada e estofado ornamentado.";
    }

    @Override
    public String sitOn() {
        return "A cadeira vitoriana oferece um assento macio e clássico.";
    }
}
