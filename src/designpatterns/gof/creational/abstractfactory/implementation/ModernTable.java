package designpatterns.gof.creational.abstractfactory.implementation;

public final class ModernTable implements Table {

    @Override
    public String getDescription() {
        return "Mesa moderna com tampo de vidro e estrutura metálica.";
    }

    @Override
    public String placeItem(String item) {
        return item + " foi colocado sobre a mesa moderna de vidro.";
    }
}
