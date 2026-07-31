package designpatterns.gof.structural.bridge.implementation;

public final class Television implements Device {

    private boolean enabled;
    private int volume = 30;

    @Override
    public String getName() {
        return "Televisão";
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void enable() {
        enabled = true;
    }

    @Override
    public void disable() {
        enabled = false;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int volume) {
        this.volume = Math.max(0, Math.min(100, volume));
    }
}
