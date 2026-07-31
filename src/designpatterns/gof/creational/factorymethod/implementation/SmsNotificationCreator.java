package designpatterns.gof.creational.factorymethod.implementation;

public final class SmsNotificationCreator extends NotificationCreator {

    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }
}
