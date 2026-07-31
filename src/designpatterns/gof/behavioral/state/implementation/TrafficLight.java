package designpatterns.gof.behavioral.state.implementation;

import java.util.Objects;

/** Context delegating state-dependent behavior to the current state object. */
public final class TrafficLight {

    private TrafficLightState state = new RedState();

    public void change() {
        state.change(this);
    }

    void setState(TrafficLightState state) {
        this.state = Objects.requireNonNull(state);
    }

    public String getStatus() {
        return state.getName() + " — " + state.getInstruction();
    }

    public String getStateName() {
        return state.getName();
    }
}
