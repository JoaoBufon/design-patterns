package designpatterns.gof.creational.factorymethod.implementation;

/** Creator containing the common workflow and delegating product creation to subclasses. */
public abstract class NotificationCreator {

    /** Template operation that uses the product returned by the factory method. */
    public final String notify(String recipient, String message) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("O destinatário é obrigatório.");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("A mensagem é obrigatória.");
        }
        Notification notification = createNotification();
        return notification.send(recipient, message);
    }

    /** Factory method specialized by each concrete creator. */
    protected abstract Notification createNotification();
}
