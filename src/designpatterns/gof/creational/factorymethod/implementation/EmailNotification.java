package designpatterns.gof.creational.factorymethod.implementation;

public final class EmailNotification implements Notification {

    @Override
    public String send(String recipient, String message) {
        return "E-mail enviado para " + recipient + ": \"" + message + "\"";
    }
}
