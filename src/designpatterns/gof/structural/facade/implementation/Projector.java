package designpatterns.gof.structural.facade.implementation;

/** One subsystem hidden behind the home-theater facade. */
public final class Projector {

    private boolean on;

    public String turnOn() {
        on = true;
        return "Projetor ligado.";
    }

    public String turnOff() {
        on = false;
        return "Projetor desligado.";
    }

    public boolean isOn() {
        return on;
    }
}
