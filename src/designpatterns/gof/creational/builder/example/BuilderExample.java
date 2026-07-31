package designpatterns.gof.creational.builder.example;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;

import designpatterns.gof.creational.builder.implementation.Computer;
import designpatterns.gof.creational.builder.implementation.ComputerBuilder;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client of the Builder implementation. */
public final class BuilderExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "Computer é um produto imutável e só pode ser criado por ComputerBuilder.\n"
                + "Cada escolha da tela chama uma etapa fluente do builder. O método build() "
                + "valida os campos obrigatórios antes de devolver um computador consistente.";
    }

    @Override
    public JPanel createComponent() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        JComboBox<String> processor = new JComboBox<>(new String[] { "Intel Core i5", "Intel Core i7",
                "AMD Ryzen 5", "AMD Ryzen 7" });
        JSpinner memory = new JSpinner(new SpinnerNumberModel(16, 4, 128, 4));
        JSpinner storage = new JSpinner(new SpinnerNumberModel(512, 128, 4096, 128));
        JCheckBox gpu = new JCheckBox("Incluir placa de vídeo dedicada");
        JComboBox<String> system = new JComboBox<>(new String[] { "Linux", "Windows", "Sem sistema" });
        JButton build = new JButton("Montar computador");

        form.add(new JLabel("Processador:"));
        form.add(processor);
        form.add(new JLabel("Memória (GB):"));
        form.add(memory);
        form.add(new JLabel("Armazenamento (GB):"));
        form.add(storage);
        form.add(new JLabel("GPU:"));
        form.add(gpu);
        form.add(new JLabel("Sistema operacional:"));
        form.add(system);
        form.add(new JLabel());
        form.add(build);

        JTextArea result = outputArea();
        build.addActionListener(event -> {
            try {
                Computer computer = new ComputerBuilder()
                        .processor((String) processor.getSelectedItem())
                        .memoryGb((Integer) memory.getValue())
                        .storageGb((Integer) storage.getValue())
                        .dedicatedGpu(gpu.isSelected())
                        .operatingSystem((String) system.getSelectedItem())
                        .build();
                result.setText("PRODUTO CONSTRUÍDO\n\n" + computer);
            } catch (IllegalStateException exception) {
                result.setText("Não foi possível construir: " + exception.getMessage());
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(result), BorderLayout.CENTER);
        build.doClick();
        return panel;
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(8, 55);
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        return output;
    }
}
