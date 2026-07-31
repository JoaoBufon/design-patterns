package designpatterns.gof.creational.factorymethod.implementation;

public final class EmailNotificationCreator extends NotificationCreator {

    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
