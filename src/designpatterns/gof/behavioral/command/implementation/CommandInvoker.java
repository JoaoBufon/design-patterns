package designpatterns.gof.behavioral.command.implementation;

import java.util.ArrayDeque;
import java.util.Deque;

/** Invoker that executes commands and stores their history for undo. */
public final class CommandInvoker {

    private final Deque<EditorCommand> history = new ArrayDeque<>();

    public void execute(EditorCommand command) {
        command.execute();
        history.push(command);
    }

    public String undo() {
        if (history.isEmpty()) {
            return "Não há comandos para desfazer.";
        }
        EditorCommand command = history.pop();
        command.undo();
        return "Desfeito: " + command.getName() + ".";
    }

    public int getHistorySize() {
        return history.size();
    }
}
