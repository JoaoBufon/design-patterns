package designpatterns.gof.behavioral.templatemethod.example;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.behavioral.templatemethod.implementation.CsvReportGenerator;
import designpatterns.gof.behavioral.templatemethod.implementation.HtmlReportGenerator;
import designpatterns.gof.behavioral.templatemethod.implementation.ReportGenerator;
import designpatterns.gof.ui.example.PatternExample;

public final class TemplateMethodExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "ReportGenerator define generate() como template method final: valida, formata "
                + "cabeçalho, corpo e rodapé nessa ordem. CsvReportGenerator e HtmlReportGenerator "
                + "especializam somente as etapas permitidas.\nA tela troca a subclasse, mas o "
                + "esqueleto do algoritmo permanece invariável.";
    }

    @Override
    public JPanel createComponent() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField title = new JTextField("Padrões estudados");
        JComboBox<String> format = new JComboBox<>(new String[] { "CSV", "HTML" });
        JTextArea entries = new JTextArea("Criacionais\nEstruturais\nComportamentais", 4, 30);
        JButton generate = new JButton("Gerar relatório");
        form.add(new JLabel("Título:"));
        form.add(title);
        form.add(new JLabel("Formato:"));
        form.add(format);
        form.add(new JLabel("Itens (um por linha):"));
        form.add(new JScrollPane(entries));
        form.add(new JLabel());
        form.add(generate);

        JTextArea output = outputArea();
        generate.addActionListener(event -> {
            ReportGenerator generator = format.getSelectedIndex() == 0
                    ? new CsvReportGenerator() : new HtmlReportGenerator();
            List<String> items = entries.getText().lines().map(String::trim)
                    .filter(item -> !item.isEmpty()).collect(Collectors.toList());
            try {
                output.setText(generator.generate(title.getText(), items));
            } catch (IllegalArgumentException exception) {
                output.setText(exception.getMessage());
            }
        });
        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(output), BorderLayout.CENTER);
        generate.doClick();
        return panel;
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(13, 55);
        output.setEditable(false);
        return output;
    }
}
