package designpatterns.gof.behavioral.command.implementation;

/** Receiver that knows how to manipulate text. */
public final class TextEditor {

    private String content = "";

    public String getContent() {
        return content;
    }

    public void append(String text) {
        content += text;
    }

    public void clear() {
        content = "";
    }

    void restore(String content) {
        this.content = content;
    }
}
