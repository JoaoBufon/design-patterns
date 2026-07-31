package designpatterns.gof.behavioral.state.implementation;

public final class GreenState implements TrafficLightState {

    @Override
    public String getName() {
        return "Verde";
    }

    @Override
    public String getInstruction() {
        return "Siga com atenção.";
    }

    @Override
    public void change(TrafficLight context) {
        context.setState(new YellowState());
    }
}
