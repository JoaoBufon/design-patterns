package designpatterns.gof.creational.factorymethod.implementation;

/** Product created by a notification creator. */
public interface Notification {

    String send(String recipient, String message);
}
