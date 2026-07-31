package designpatterns.gof.creational.abstractfactory.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.creational.abstractfactory.implementation.Chair;
import designpatterns.gof.creational.abstractfactory.implementation.FurnitureFactory;
import designpatterns.gof.creational.abstractfactory.implementation.ModernFurnitureFactory;
import designpatterns.gof.creational.abstractfactory.implementation.Table;
import designpatterns.gof.creational.abstractfactory.implementation.VictorianFurnitureFactory;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client that makes family creation and compatibility visible. */
public final class AbstractFactoryExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "FurnitureFactory cria dois tipos de produto da mesma família. A visualização destaca "
                + "a fábrica concreta escolhida e as classes concretas devolvidas pelos contratos "
                + "Chair e Table, mostrando por que os produtos permanecem compatíveis.";
    }

    @Override
    public JPanel createComponent() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> family = new JComboBox<>(new String[] { "Moderna", "Vitoriana" });
        JTextField item = new JTextField("livro", 10);
        JButton create = new JButton("Factory: criar família completa");
        controls.add(new JLabel("Família:"));
        controls.add(family);
        controls.add(new JLabel("Objeto sobre a mesa:"));
        controls.add(item);
        controls.add(create);

        JLabel factoryStatus = ExampleVisualSupport.statusLabel("");
        JLabel chairStatus = ExampleVisualSupport.statusLabel("");
        JLabel tableStatus = ExampleVisualSupport.statusLabel("");
        JPanel factoryCard = ExampleVisualSupport.participantCard(
                "FurnitureFactory", "ABSTRACT FACTORY", factoryStatus);
        JPanel chairCard = ExampleVisualSupport.participantCard(
                "Chair", "ABSTRACT PRODUCT A", chairStatus);
        JPanel tableCard = ExampleVisualSupport.participantCard(
                "Table", "ABSTRACT PRODUCT B", tableStatus);
        ExampleVisualSupport.setCardState(factoryCard, factoryStatus, VisualState.IDLE,
                "Nenhuma fábrica concreta selecionada pelo cliente");
        ExampleVisualSupport.setCardState(chairCard, chairStatus, VisualState.SKIPPED,
                "Aguardando createChair()");
        ExampleVisualSupport.setCardState(tableCard, tableStatus, VisualState.SKIPPED,
                "Aguardando createTable()");

        JPanel products = new JPanel(new GridLayout(2, 1, 0, 8));
        products.add(chairCard);
        products.add(tableCard);
        JPanel diagram = ExampleVisualSupport.horizontalFlow(factoryCard,
                ExampleVisualSupport.arrow(
                        "createChair() ──▶ Produto A<br><br>createTable() ──▶ Produto B"),
                products);

        JTextArea log = ExampleVisualSupport.eventLog(8);
        log.setText("CRIAÇÃO DA FAMÍLIA\nEscolha uma variante e peça os produtos à fábrica abstrata.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.62);
        visualization.setDividerLocation(275);
        visualization.setBorder(null);

        create.addActionListener(event -> {
            FurnitureFactory factory = family.getSelectedIndex() == 0
                    ? new ModernFurnitureFactory() : new VictorianFurnitureFactory();
            Chair chair = factory.createChair();
            Table table = factory.createTable();
            String placedItem = item.getText().isBlank() ? "objeto" : item.getText().trim();
            VisualState familyState = family.getSelectedIndex() == 0
                    ? VisualState.ACTIVE : VisualState.WARNING;
            ExampleVisualSupport.setCardState(factoryCard, factoryStatus, familyState,
                    "CONCRETA: " + factory.getClass().getSimpleName()
                    + "<br>Criou todos os produtos da variante " + family.getSelectedItem());
            ExampleVisualSupport.setCardState(chairCard, chairStatus, VisualState.SUCCESS,
                    "CONCRETO: " + chair.getClass().getSimpleName()
                    + "<br>Retornado como interface Chair<br>" + chair.sitOn());
            ExampleVisualSupport.setCardState(tableCard, tableStatus, VisualState.SUCCESS,
                    "CONCRETO: " + table.getClass().getSimpleName()
                    + "<br>Retornado como interface Table<br>" + table.placeItem(placedItem));
            log.setText("CLIENTE CONHECE: FurnitureFactory, Chair e Table\n\n"
                    + "1. Selecionou " + factory.getClass().getSimpleName() + ".\n"
                    + "2. factory.createChair() → " + chair.getClass().getSimpleName() + "\n"
                    + "3. factory.createTable() → " + table.getClass().getSimpleName() + "\n"
                    + "4. Compatibilidade garantida: ambos vieram da família "
                    + family.getSelectedItem() + ".\n\n"
                    + chair.getDescription() + "\n" + table.getDescription());
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }
}
