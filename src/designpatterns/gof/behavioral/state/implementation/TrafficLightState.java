package designpatterns.gof.behavioral.state.implementation;

/** State contract that owns behavior and transition logic. */
public interface TrafficLightState {

    String getName();

    String getInstruction();

    void change(TrafficLight context);
}
