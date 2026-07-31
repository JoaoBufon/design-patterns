package designpatterns.gof.structural.decorator.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;

import designpatterns.gof.structural.decorator.implementation.Beverage;
import designpatterns.gof.structural.decorator.implementation.ChocolateDecorator;
import designpatterns.gof.structural.decorator.implementation.MilkDecorator;
import designpatterns.gof.structural.decorator.implementation.SimpleCoffee;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client that displays the decorator object chain. */
public final class DecoratorExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "A tela desenha o componente-base e até duas camadas que o envolvem. O usuário pode "
                + "alterar inclusive a ordem dos decorators e observar como cada chamada percorre "
                + "a cadeia acumulando descrição e custo.";
    }

    @Override
    public JPanel createComponent() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JCheckBox milk = new JCheckBox("Leite", true);
        JCheckBox chocolate = new JCheckBox("Chocolate", true);
        JComboBox<String> order = new JComboBox<>(new String[] {
                "Leite interno → Chocolate externo", "Chocolate interno → Leite externo" });
        JButton prepare = new JButton("Montar cadeia Decorator");
        controls.add(new JLabel("Camadas:"));
        controls.add(milk);
        controls.add(chocolate);
        controls.add(new JLabel("Ordem:"));
        controls.add(order);
        controls.add(prepare);

        JLabel baseStatus = ExampleVisualSupport.statusLabel("");
        JLabel firstStatus = ExampleVisualSupport.statusLabel("");
        JLabel secondStatus = ExampleVisualSupport.statusLabel("");
        JPanel baseCard = ExampleVisualSupport.participantCard(
                "SimpleCoffee", "CONCRETE COMPONENT", baseStatus);
        JPanel firstCard = ExampleVisualSupport.participantCard(
                "Decorator #1", "CAMADA INTERNA", firstStatus);
        JPanel secondCard = ExampleVisualSupport.participantCard(
                "Decorator #2", "CAMADA EXTERNA / objeto final", secondStatus);
        ExampleVisualSupport.setCardState(baseCard, baseStatus, VisualState.ACTIVE,
                "Beverage base<br>Custo inicial: R$ 5,00");
        ExampleVisualSupport.setCardState(firstCard, firstStatus, VisualState.SKIPPED,
                "Nenhuma camada montada");
        ExampleVisualSupport.setCardState(secondCard, secondStatus, VisualState.SKIPPED,
                "Nenhuma camada montada");

        JPanel diagram = ExampleVisualSupport.horizontalFlow(baseCard,
                ExampleVisualSupport.arrow("é envolvido por<br>────▶"), firstCard,
                ExampleVisualSupport.arrow("é envolvido por<br>────▶"), secondCard);

        JTextArea log = ExampleVisualSupport.eventLog(8);
        log.setText("COMPOSIÇÃO EM TEMPO DE EXECUÇÃO\nEscolha as camadas e monte a cadeia.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.60);
        visualization.setDividerLocation(260);
        visualization.setBorder(null);

        prepare.addActionListener(event -> {
            Beverage beverage = new SimpleCoffee();
            String firstName = null;
            String secondName = null;
            if (milk.isSelected() && chocolate.isSelected()) {
                if (order.getSelectedIndex() == 0) {
                    beverage = new MilkDecorator(beverage);
                    firstName = "MilkDecorator";
                    beverage = new ChocolateDecorator(beverage);
                    secondName = "ChocolateDecorator";
                } else {
                    beverage = new ChocolateDecorator(beverage);
                    firstName = "ChocolateDecorator";
                    beverage = new MilkDecorator(beverage);
                    secondName = "MilkDecorator";
                }
            } else if (milk.isSelected()) {
                beverage = new MilkDecorator(beverage);
                firstName = "MilkDecorator";
            } else if (chocolate.isSelected()) {
                beverage = new ChocolateDecorator(beverage);
                firstName = "ChocolateDecorator";
            }

            ExampleVisualSupport.setCardState(baseCard, baseStatus, VisualState.ACTIVE,
                    "SimpleCoffee.getCost() = R$ 5,00<br>Ponto final da delegação");
            showDecorator(firstCard, firstStatus, firstName, "INTERNA");
            showDecorator(secondCard, secondStatus, secondName, "EXTERNA");
            String price = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"))
                    .format(beverage.getCost());
            String outermost = secondName != null ? secondName
                    : firstName != null ? firstName : "SimpleCoffee";
            log.setText("OBJETO VISTO PELO CLIENTE: Beverage → " + outermost + "\n\n"
                    + "CHAMADA getDescription()/getCost()\n"
                    + "1. Entra no objeto externo.\n"
                    + "2. Cada decorator delega à camada interna.\n"
                    + "3. SimpleCoffee devolve o valor base.\n"
                    + "4. A volta da chamada acumula cada adicional.\n\n"
                    + "RESULTADO: " + beverage.getDescription() + "\nTOTAL: " + price);
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }

    private void showDecorator(JPanel card, JLabel status, String className, String position) {
        if (className == null) {
            ExampleVisualSupport.setCardState(card, status, VisualState.SKIPPED,
                    "CAMADA AUSENTE<br>A composição funciona sem ela");
        } else {
            String addition = "MilkDecorator".equals(className) ? "+ R$ 1,50" : "+ R$ 2,00";
            ExampleVisualSupport.setCardState(card, status, VisualState.SUCCESS,
                    className + "<br>POSIÇÃO " + position + "<br>Delega e acrescenta " + addition);
        }
    }
}
