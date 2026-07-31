package designpatterns.gof.behavioral.state.implementation;

public final class RedState implements TrafficLightState {

    @Override
    public String getName() {
        return "Vermelho";
    }

    @Override
    public String getInstruction() {
        return "Pare e aguarde.";
    }

    @Override
    public void change(TrafficLight context) {
        context.setState(new GreenState());
    }
}
