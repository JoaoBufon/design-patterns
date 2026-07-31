package designpatterns.gof.behavioral.chainofresponsibility.implementation;

public final class ManagementSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == RequestLevel.CRITICAL;
    }

    @Override
    protected String getName() {
        return "Gerência";
    }
}
