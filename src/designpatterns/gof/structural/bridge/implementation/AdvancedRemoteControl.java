package designpatterns.gof.structural.bridge.implementation;

/** Refined abstraction that adds behavior without changing any device implementation. */
public final class AdvancedRemoteControl extends RemoteControl {

    public AdvancedRemoteControl(Device device) {
        super(device);
    }

    public void mute() {
        device.setVolume(0);
    }
}
