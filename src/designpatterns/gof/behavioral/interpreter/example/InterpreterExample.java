package designpatterns.gof.behavioral.interpreter.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.behavioral.interpreter.implementation.Expression;
import designpatterns.gof.behavioral.interpreter.implementation.ExpressionParser;
import designpatterns.gof.ui.example.PatternExample;

public final class InterpreterExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "Expression representa a gramática. NumberExpression é terminal; AddExpression e "
                + "SubtractExpression são expressões não terminais que combinam outras expressões.\n"
                + "ExpressionParser transforma a entrada em uma árvore e interpret() a avalia "
                + "recursivamente da esquerda para a direita.";
    }

    @Override
    public JPanel createComponent() {
        ExpressionParser parser = new ExpressionParser();
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField source = new JTextField("10 + 5 - 3", 24);
        JButton interpret = new JButton("Interpretar");
        controls.add(new JLabel("Expressão:"));
        controls.add(source);
        controls.add(interpret);

        JTextArea output = outputArea();
        interpret.addActionListener(event -> {
            try {
                Expression expression = parser.parse(source.getText());
                output.setText("Gramática: inteiro ((+|-) inteiro)*\n\nResultado interpretado: "
                        + expression.interpret());
            } catch (IllegalArgumentException exception) {
                output.setText("Expressão inválida: " + exception.getMessage());
            }
        });
        panel.add(new JLabel("Separe números e operadores por espaços."), BorderLayout.NORTH);
        panel.add(controls, BorderLayout.CENTER);
        panel.add(new JScrollPane(output), BorderLayout.SOUTH);
        interpret.doClick();
        return panel;
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(8, 55);
        output.setEditable(false);
        return output;
    }
}
