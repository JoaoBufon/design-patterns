package designpatterns.gof.behavioral.observer.implementation;

/** Observer notified when the station publishes a temperature. */
public interface WeatherObserver {

    void update(double temperature);

    String getDisplayText();
}
