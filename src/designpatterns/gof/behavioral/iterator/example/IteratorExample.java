package designpatterns.gof.behavioral.iterator.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import designpatterns.gof.behavioral.iterator.implementation.Book;
import designpatterns.gof.behavioral.iterator.implementation.BookCollection;
import designpatterns.gof.ui.example.PatternExample;

public final class IteratorExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "BookCollection é o Aggregate e esconde sua lista interna. Seu iterator() cria um "
                + "BookIterator, que mantém a posição da travessia sobre uma fotografia da coleção.\n"
                + "A tela usa apenas hasNext() e next(); reiniciar cria um iterator independente.";
    }

    @Override
    public JPanel createComponent() {
        BookCollection library = new BookCollection();
        library.add(new Book("Design Patterns", "Gang of Four"));
        library.add(new Book("Effective Java", "Joshua Bloch"));
        library.add(new Book("Clean Code", "Robert C. Martin"));
        AtomicReference<Iterator<Book>> iterator = new AtomicReference<>(library.iterator());

        JPanel panel = new JPanel(new BorderLayout(10, 12));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton next = new JButton("Próximo livro");
        JButton reset = new JButton("Reiniciar iterator");
        controls.add(new JLabel("Coleção com " + library.size() + " livros:"));
        controls.add(next);
        controls.add(reset);

        JTextArea output = outputArea();
        next.addActionListener(event -> {
            Iterator<Book> current = iterator.get();
            output.append(current.hasNext() ? "• " + current.next() + "\n" : "Fim da coleção.\n");
        });
        reset.addActionListener(event -> {
            iterator.set(library.iterator());
            output.setText("Novo BookIterator criado.\n");
        });
        panel.add(controls, BorderLayout.NORTH);
        panel.add(new JScrollPane(output), BorderLayout.CENTER);
        reset.doClick();
        return panel;
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(13, 55);
        output.setEditable(false);
        return output;
    }
}
