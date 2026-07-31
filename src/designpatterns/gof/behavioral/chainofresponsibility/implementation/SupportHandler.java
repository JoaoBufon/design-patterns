package designpatterns.gof.behavioral.chainofresponsibility.implementation;

/** Base handler responsible for forwarding requests it cannot process. */
public abstract class SupportHandler {

    private SupportHandler next;

    public SupportHandler setNext(SupportHandler next) {
        this.next = next;
        return next;
    }

    public final String handle(SupportRequest request) {
        if (canHandle(request)) {
            return getName() + " resolveu: " + request.getDescription();
        }
        if (next != null) {
            return getName() + " encaminhou a solicitação.\n" + next.handle(request);
        }
        return getName() + " não encontrou um responsável para a solicitação.";
    }

    protected abstract boolean canHandle(SupportRequest request);

    protected abstract String getName();
}
