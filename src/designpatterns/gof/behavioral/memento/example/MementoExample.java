package designpatterns.gof.behavioral.memento.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import designpatterns.gof.behavioral.memento.implementation.DocumentHistory;
import designpatterns.gof.behavioral.memento.implementation.TextDocument;
import designpatterns.gof.ui.example.PatternExample;

public final class MementoExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "TextDocument é o Originator e cria objetos TextDocument.Memento cujo conteúdo é "
                + "privado. DocumentHistory é o Caretaker: guarda as fotografias sem interpretá-las.\n"
                + "A tela salva checkpoints e restaura o último estado, preservando o encapsulamento "
                + "do documento.";
    }

    @Override
    public JPanel createComponent() {
        TextDocument document = new TextDocument();
        DocumentHistory history = new DocumentHistory();
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JTextArea editor = new JTextArea("Primeira versão do documento.", 12, 55);
        editor.setLineWrap(true);
        editor.setWrapStyleWord(true);
        JLabel status = new JLabel("Nenhum checkpoint salvo.");
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton save = new JButton("Salvar checkpoint");
        JButton restore = new JButton("Restaurar último");
        controls.add(save);
        controls.add(restore);
        controls.add(status);

        save.addActionListener(event -> {
            document.setContent(editor.getText());
            history.save(document);
            status.setText("Checkpoints armazenados: " + history.size());
        });
        restore.addActionListener(event -> {
            if (history.restoreLast(document)) {
                editor.setText(document.getContent());
                status.setText("Estado restaurado. Restantes: " + history.size());
            } else {
                status.setText("Não há checkpoints para restaurar.");
            }
        });

        panel.add(new JLabel("Salve, altere o texto e restaure uma fotografia anterior."),
                BorderLayout.NORTH);
        panel.add(new JScrollPane(editor), BorderLayout.CENTER);
        panel.add(controls, BorderLayout.SOUTH);
        return panel;
    }
}
