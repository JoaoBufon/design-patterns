package designpatterns.gof.behavioral.command.implementation;

/** Command supporting execution and reversal. */
public interface EditorCommand {

    void execute();

    void undo();

    String getName();
}
