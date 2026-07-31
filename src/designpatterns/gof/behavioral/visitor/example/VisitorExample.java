package designpatterns.gof.behavioral.visitor.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;

import designpatterns.gof.behavioral.visitor.implementation.AreaVisitor;
import designpatterns.gof.behavioral.visitor.implementation.Circle;
import designpatterns.gof.behavioral.visitor.implementation.Drawing;
import designpatterns.gof.behavioral.visitor.implementation.ExportVisitor;
import designpatterns.gof.behavioral.visitor.implementation.Rectangle;
import designpatterns.gof.ui.example.PatternExample;

public final class VisitorExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "Circle e Rectangle são Elements e implementam accept() com dupla seleção. "
                + "AreaVisitor calcula áreas e ExportVisitor produz texto; Drawing é a estrutura "
                + "heterogênea visitada.\nA tela adiciona formas e aplica novas operações sem "
                + "incluir cálculo ou exportação nas classes dos elementos.";
    }

    @Override
    public JPanel createComponent() {
        Drawing drawing = new Drawing();
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> shape = new JComboBox<>(new String[] { "Círculo", "Retângulo" });
        JSpinner firstDimension = new JSpinner(new SpinnerNumberModel(3.0, 0.1, 1000.0, 0.5));
        JSpinner secondDimension = new JSpinner(new SpinnerNumberModel(4.0, 0.1, 1000.0, 0.5));
        JLabel firstLabel = new JLabel("Raio:");
        JLabel secondLabel = new JLabel("Altura:");
        JButton add = new JButton("Adicionar e visitar");
        controls.add(shape);
        controls.add(firstLabel);
        controls.add(firstDimension);
        controls.add(secondLabel);
        controls.add(secondDimension);
        controls.add(add);

        JTextArea output = outputArea();
        Runnable updateFields = () -> {
            boolean rectangle = shape.getSelectedIndex() == 1;
            firstLabel.setText(rectangle ? "Largura:" : "Raio:");
            secondLabel.setVisible(rectangle);
            secondDimension.setVisible(rectangle);
        };
        Runnable refresh = () -> {
            List<String> exports = drawing.acceptAll(new ExportVisitor());
            double totalArea = drawing.acceptAll(new AreaVisitor()).stream()
                    .mapToDouble(Double::doubleValue).sum();
            output.setText("EXPORT VISITOR\n" + String.join("\n", exports)
                    + String.format("\n\nAREA VISITOR\nÁrea total: %.2f", totalArea));
        };
        shape.addActionListener(event -> updateFields.run());
        add.addActionListener(event -> {
            double first = ((Number) firstDimension.getValue()).doubleValue();
            if (shape.getSelectedIndex() == 0) {
                drawing.add(new Circle(first));
            } else {
                double second = ((Number) secondDimension.getValue()).doubleValue();
                drawing.add(new Rectangle(first, second));
            }
            refresh.run();
        });
        panel.add(new JLabel("Aplique dois visitors diferentes à mesma coleção de formas."),
                BorderLayout.NORTH);
        panel.add(controls, BorderLayout.CENTER);
        panel.add(new JScrollPane(output), BorderLayout.SOUTH);
        updateFields.run();
        add.doClick();
        return panel;
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(13, 55);
        output.setEditable(false);
        return output;
    }
}
