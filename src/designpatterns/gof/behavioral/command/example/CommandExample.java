package designpatterns.gof.behavioral.command.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.behavioral.command.implementation.AddTextCommand;
import designpatterns.gof.behavioral.command.implementation.ClearTextCommand;
import designpatterns.gof.behavioral.command.implementation.CommandInvoker;
import designpatterns.gof.behavioral.command.implementation.TextEditor;
import designpatterns.gof.ui.example.PatternExample;

public final class CommandExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "TextEditor é o Receiver. AddTextCommand e ClearTextCommand encapsulam ações e o "
                + "estado necessário para revertê-las. CommandInvoker executa os comandos e mantém "
                + "uma pilha de histórico.\nOs botões criam objetos Command; Desfazer não precisa "
                + "conhecer qual operação concreta será revertida.";
    }

    @Override
    public JPanel createComponent() {
        TextEditor editor = new TextEditor();
        CommandInvoker invoker = new CommandInvoker();
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField text = new JTextField("Olá, Command! ", 20);
        JButton add = new JButton("Adicionar");
        JButton clear = new JButton("Limpar");
        JButton undo = new JButton("Desfazer");
        controls.add(new JLabel("Texto:"));
        controls.add(text);
        controls.add(add);
        controls.add(clear);
        controls.add(undo);

        JTextArea output = outputArea();
        Runnable refresh = () -> output.setText("CONTEÚDO DO RECEIVER\n" + editor.getContent()
                + "\n\nComandos no histórico: " + invoker.getHistorySize());
        add.addActionListener(event -> {
            try {
                invoker.execute(new AddTextCommand(editor, text.getText()));
                refresh.run();
            } catch (IllegalArgumentException exception) {
                output.setText(exception.getMessage());
            }
        });
        clear.addActionListener(event -> { invoker.execute(new ClearTextCommand(editor)); refresh.run(); });
        undo.addActionListener(event -> { String result = invoker.undo(); refresh.run(); output.append("\n" + result); });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(new JScrollPane(output), BorderLayout.CENTER);
        refresh.run();
        return panel;
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(13, 55);
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        return output;
    }
}
