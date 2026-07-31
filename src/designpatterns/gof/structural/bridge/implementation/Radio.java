package designpatterns.gof.structural.bridge.implementation;

public final class Radio implements Device {

    private boolean enabled;
    private int volume = 20;

    @Override
    public String getName() {
        return "Rádio";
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
