package designpatterns.gof.behavioral.observer.implementation;

public final class StatisticsDisplay implements WeatherObserver {

    private double total;
    private int count;

    @Override
    public void update(double temperature) {
        total += temperature;
        count++;
    }

    @Override
    public String getDisplayText() {
        return count == 0 ? "Média: aguardando medições"
                : String.format("Média de %d medição(ões): %.1f °C", count, total / count);
    }
}
