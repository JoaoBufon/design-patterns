package designpatterns.gof.behavioral.mediator.implementation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Colleague that communicates only through the mediator. */
public final class ChatUser {

    private final String name;
    private final ChatMediator mediator;
    private final List<String> inbox = new ArrayList<>();

    public ChatUser(String name, ChatMediator mediator) {
        if (Objects.requireNonNull(name).isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório.");
        }
        this.name = name;
        this.mediator = Objects.requireNonNull(mediator);
        mediator.register(this);
    }

    public String getName() {
        return name;
    }

    public void send(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("A mensagem é obrigatória.");
        }
        mediator.send(message, this);
    }

    void receive(String message) {
        inbox.add(message);
    }

    public List<String> getInbox() {
        return Collections.unmodifiableList(inbox);
    }
}
