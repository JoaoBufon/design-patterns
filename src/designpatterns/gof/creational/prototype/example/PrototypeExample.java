package designpatterns.gof.creational.prototype.example;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.creational.prototype.implementation.DocumentTemplate;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client of the Prototype implementation. */
public final class PrototypeExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "DocumentTemplate implementa Prototype<DocumentTemplate> e cria a cópia por meio "
                + "de um construtor de cópia privado.\nA lista de seções também é copiada, então "
                + "alterar o clone não modifica o protótipo armazenado no catálogo da tela.";
    }

    @Override
    public JPanel createComponent() {
        Map<String, DocumentTemplate> templates = createTemplates();
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        JComboBox<String> template = new JComboBox<>(templates.keySet().toArray(new String[0]));
        JTextField title = new JTextField("Documento personalizado");
        JTextField extraSection = new JTextField("Anotações do usuário");
        JButton clone = new JButton("Clonar e personalizar");

        form.add(new JLabel("Protótipo:"));
        form.add(template);
        form.add(new JLabel("Título da cópia:"));
        form.add(title);
        form.add(new JLabel("Nova seção:"));
        form.add(extraSection);
        form.add(new JLabel());
        form.add(clone);

        JTextArea result = outputArea();
        clone.addActionListener(event -> {
            DocumentTemplate original = templates.get(template.getSelectedItem());
            try {
                DocumentTemplate copy = original.copy();
                copy.setTitle(title.getText());
                if (!extraSection.getText().isBlank()) {
                    copy.addSection(extraSection.getText().trim());
                }
                result.setText("PROTÓTIPO ORIGINAL (permanece igual)\n" + original
                        + "\n\nCÓPIA PERSONALIZADA\n" + copy);
            } catch (IllegalArgumentException exception) {
                result.setText("Não foi possível personalizar: " + exception.getMessage());
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(result), BorderLayout.CENTER);
        clone.doClick();
        return panel;
    }

    private Map<String, DocumentTemplate> createTemplates() {
        Map<String, DocumentTemplate> templates = new LinkedHashMap<>();
        templates.put("Currículo", new DocumentTemplate("Modelo de currículo",
                List.of("Dados pessoais", "Experiência", "Formação")));
        templates.put("Relatório", new DocumentTemplate("Modelo de relatório",
                List.of("Resumo", "Resultados", "Conclusão")));
        return templates;
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(12, 55);
        output.setEditable(false);
        return output;
    }
}
