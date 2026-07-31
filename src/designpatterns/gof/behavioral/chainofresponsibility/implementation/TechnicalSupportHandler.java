package designpatterns.gof.behavioral.chainofresponsibility.implementation;

public final class TechnicalSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == RequestLevel.TECHNICAL;
    }

    @Override
    protected String getName() {
        return "Suporte técnico";
    }
}
