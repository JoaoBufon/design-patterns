package designpatterns.gof.behavioral.mediator.implementation;

/** Mediator contract for user registration and message distribution. */
public interface ChatMediator {

    void register(ChatUser user);

    void send(String message, ChatUser sender);
}
