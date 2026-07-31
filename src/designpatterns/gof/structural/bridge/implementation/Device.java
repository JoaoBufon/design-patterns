package designpatterns.gof.structural.bridge.implementation;

/** Implementation side of the bridge. */
public interface Device {

    String getName();

    boolean isEnabled();

    void enable();

    void disable();

    int getVolume();

    void setVolume(int volume);
}
