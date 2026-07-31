package designpatterns.gof.structural.composite.example;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import designpatterns.gof.structural.composite.implementation.Directory;
import designpatterns.gof.structural.composite.implementation.FileItem;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client of a composite file-system tree. */
public final class CompositeExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "FileSystemNode é o Component comum. FileItem é uma folha e Directory é o "
                + "Composite que mantém outros FileSystemNode.\nO tamanho e a impressão da raiz "
                + "são calculados recursivamente, tratando arquivos e subdiretórios pela mesma "
                + "interface.";
    }

    @Override
    public JPanel createComponent() {
        Directory root = new Directory("estudos");
        Directory examples = new Directory("exemplos");
        root.add(new FileItem("README.md", 2400));
        root.add(examples);

        JPanel panel = new JPanel(new BorderLayout(12, 12));
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        JComboBox<String> destination = new JComboBox<>(new String[] { "estudos", "exemplos" });
        JTextField name = new JTextField("novo-exemplo.java");
        JSpinner size = new JSpinner(new SpinnerNumberModel(1024, 0, 1000000, 128));
        JButton add = new JButton("Adicionar arquivo");
        form.add(new JLabel("Diretório de destino:"));
        form.add(destination);
        form.add(new JLabel("Nome do arquivo:"));
        form.add(name);
        form.add(new JLabel("Tamanho em bytes:"));
        form.add(size);
        form.add(new JLabel());
        form.add(add);

        JTextArea output = outputArea();
        Runnable refresh = () -> output.setText(root.print("")
                + "\n\nTamanho calculado pela raiz: " + root.getSizeBytes() + " bytes");
        add.addActionListener(event -> {
            try {
                Directory selected = destination.getSelectedIndex() == 0 ? root : examples;
                selected.add(new FileItem(name.getText().trim(), ((Number) size.getValue()).longValue()));
                refresh.run();
            } catch (RuntimeException exception) {
                output.setText("Não foi possível adicionar: " + exception.getMessage());
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(output), BorderLayout.CENTER);
        refresh.run();
        return panel;
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(14, 55);
        output.setEditable(false);
        return output;
    }
}
