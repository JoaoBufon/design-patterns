package designpatterns.gof.structural.bridge.implementation;

import java.util.Objects;

/** Abstraction that delegates device-specific work through the bridge. */
public class RemoteControl {

    protected final Device device;

    public RemoteControl(Device device) {
        this.device = Objects.requireNonNull(device);
    }

    public void togglePower() {
        if (device.isEnabled()) {
            device.disable();
        } else {
            device.enable();
        }
    }

    public void volumeUp() {
        device.setVolume(device.getVolume() + 10);
    }

    public void volumeDown() {
        device.setVolume(device.getVolume() - 10);
    }

    public String status() {
        return device.getName() + " — " + (device.isEnabled() ? "ligado" : "desligado")
                + ", volume " + device.getVolume() + ".";
    }
}
