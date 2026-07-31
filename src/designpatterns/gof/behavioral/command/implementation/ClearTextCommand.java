package designpatterns.gof.behavioral.command.implementation;

import java.util.Objects;

public final class ClearTextCommand implements EditorCommand {

    private final TextEditor editor;
    private String previousContent;

    public ClearTextCommand(TextEditor editor) {
        this.editor = Objects.requireNonNull(editor);
    }

    @Override
    public void execute() {
        previousContent = editor.getContent();
        editor.clear();
    }

    @Override
    public void undo() {
        editor.restore(previousContent);
    }

    @Override
    public String getName() {
        return "Limpar texto";
    }
}
