package designpatterns.gof.creational.abstractfactory.implementation;

public final class VictorianTable implements Table {

    @Override
    public String getDescription() {
        return "Mesa vitoriana de madeira escura com pés ornamentados.";
    }

    @Override
    public String placeItem(String item) {
        return item + " foi colocado sobre a mesa vitoriana de madeira.";
    }
}
