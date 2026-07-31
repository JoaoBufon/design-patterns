package designpatterns.gof.behavioral.observer.implementation;

public final class CurrentConditionsDisplay implements WeatherObserver {

    private double lastTemperature;
    private boolean updated;

    @Override
    public void update(double temperature) {
        lastTemperature = temperature;
        updated = true;
    }

    @Override
    public String getDisplayText() {
        return updated ? String.format("Condição atual: %.1f °C", lastTemperature)
                : "Condição atual: aguardando medição";
    }
}
