package designpatterns.gof.creational.factorymethod.implementation;

public final class SmsNotification implements Notification {

    @Override
    public String send(String recipient, String message) {
        return "SMS enviado para " + recipient + ": \"" + message + "\"";
    }
}
