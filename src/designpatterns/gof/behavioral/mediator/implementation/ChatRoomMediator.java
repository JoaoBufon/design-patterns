package designpatterns.gof.behavioral.mediator.implementation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Concrete mediator that owns all many-to-many communication rules. */
public final class ChatRoomMediator implements ChatMediator {

    private final List<ChatUser> users = new ArrayList<>();
    private final List<String> transcript = new ArrayList<>();

    @Override
    public void register(ChatUser user) {
        if (!users.contains(user)) {
            users.add(user);
        }
    }

    @Override
    public void send(String message, ChatUser sender) {
        String entry = sender.getName() + ": " + message;
        transcript.add(entry);
        users.stream().filter(user -> user != sender).forEach(user -> user.receive(entry));
    }

    public List<String> getTranscript() {
        return Collections.unmodifiableList(transcript);
    }
}
