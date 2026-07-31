package designpatterns.gof.behavioral.strategy.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;

import designpatterns.gof.behavioral.strategy.implementation.ExpressShipping;
import designpatterns.gof.behavioral.strategy.implementation.Order;
import designpatterns.gof.behavioral.strategy.implementation.ShippingStrategy;
import designpatterns.gof.behavioral.strategy.implementation.StandardShipping;
import designpatterns.gof.behavioral.strategy.implementation.StorePickup;
import designpatterns.gof.ui.example.PatternExample;

public final class StrategyExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "ShippingStrategy define a família de algoritmos. StandardShipping, ExpressShipping "
                + "e StorePickup calculam o frete de formas diferentes.\nOrder é o Context e delega "
                + "o cálculo à estratégia selecionada pela tela, podendo substituí-la em execução "
                + "sem alterar a classe do pedido.";
    }

    @Override
    public JPanel createComponent() {
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JSpinner weight = new JSpinner(new SpinnerNumberModel(2.5, 0.1, 1000.0, 0.5));
        JComboBox<String> strategy = new JComboBox<>(new String[] {
                "Entrega padrão", "Entrega expressa", "Retirada na loja" });
        JButton calculate = new JButton("Calcular frete");
        controls.add(new JLabel("Peso (kg):"));
        controls.add(weight);
        controls.add(new JLabel("Estratégia:"));
        controls.add(strategy);
        controls.add(calculate);

        JTextArea output = outputArea();
        calculate.addActionListener(event -> {
            ShippingStrategy selected = selectedStrategy(strategy.getSelectedIndex());
            Order order = new Order(((Number) weight.getValue()).doubleValue(), selected);
            String price = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"))
                    .format(order.calculateShipping());
            output.setText("Strategy utilizada: " + order.getStrategyName()
                    + "\nCusto calculado: " + price);
        });
        panel.add(new JLabel("Troque o algoritmo sem modificar o contexto Order."), BorderLayout.NORTH);
        panel.add(controls, BorderLayout.CENTER);
        panel.add(new JScrollPane(output), BorderLayout.SOUTH);
        calculate.doClick();
        return panel;
    }

    private ShippingStrategy selectedStrategy(int index) {
        if (index == 1) return new ExpressShipping();
        if (index == 2) return new StorePickup();
        return new StandardShipping();
    }

    private JTextArea outputArea() {
        JTextArea output = new JTextArea(8, 55);
        output.setEditable(false);
        return output;
    }
}
