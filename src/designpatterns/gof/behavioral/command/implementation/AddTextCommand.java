package designpatterns.gof.behavioral.command.implementation;

import java.util.Objects;

public final class AddTextCommand implements EditorCommand {

    private final TextEditor editor;
    private final String text;
    private String previousContent;

    public AddTextCommand(TextEditor editor, String text) {
        this.editor = Objects.requireNonNull(editor);
        if (Objects.requireNonNull(text).isEmpty()) {
            throw new IllegalArgumentException("O texto não pode estar vazio.");
        }
        this.text = text;
    }

    @Override
    public void execute() {
        previousContent = editor.getContent();
        editor.append(text);
    }

    @Override
    public void undo() {
        editor.restore(previousContent);
    }

    @Override
    public String getName() {
        return "Adicionar texto";
    }
}
