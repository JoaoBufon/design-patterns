package designpatterns.gof.behavioral.observer.implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Subject responsible for subscriptions and notifications. */
public final class WeatherStation {

    private final List<WeatherObserver> observers = new ArrayList<>();
    private double temperature;

    public void attach(WeatherObserver observer) {
        WeatherObserver checked = Objects.requireNonNull(observer);
        if (!observers.contains(checked)) {
            observers.add(checked);
        }
    }

    public void detach(WeatherObserver observer) {
        observers.remove(observer);
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
        new ArrayList<>(observers).forEach(observer -> observer.update(temperature));
    }

    public double getTemperature() {
        return temperature;
    }

    public int getObserverCount() {
        return observers.size();
    }
}
