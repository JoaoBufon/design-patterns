package designpatterns.gof.behavioral.chainofresponsibility.implementation;

public final class BasicSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == RequestLevel.BASIC;
    }

    @Override
    protected String getName() {
        return "Atendimento básico";
    }
}
