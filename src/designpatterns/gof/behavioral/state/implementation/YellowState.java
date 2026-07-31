package designpatterns.gof.behavioral.state.implementation;

public final class YellowState implements TrafficLightState {

    @Override
    public String getName() {
        return "Amarelo";
    }

    @Override
    public String getInstruction() {
        return "Reduza a velocidade.";
    }

    @Override
    public void change(TrafficLight context) {
        context.setState(new RedState());
    }
}
