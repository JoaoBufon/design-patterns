package designpatterns.gof.structural.facade.implementation;

/** Audio subsystem hidden behind the facade. */
public final class SoundSystem {

    private int volume;

    public String turnOn(int initialVolume) {
        volume = initialVolume;
        return "Som ligado no volume " + volume + ".";
    }

    public String turnOff() {
        volume = 0;
        return "Som desligado.";
    }

    public int getVolume() {
        return volume;
    }
}
