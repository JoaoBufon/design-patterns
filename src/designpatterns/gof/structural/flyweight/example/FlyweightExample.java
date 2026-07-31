package designpatterns.gof.structural.flyweight.example;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;

import designpatterns.gof.structural.flyweight.implementation.PlantedTree;
import designpatterns.gof.structural.flyweight.implementation.TreeType;
import designpatterns.gof.structural.flyweight.implementation.TreeTypeFactory;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client that makes flyweight sharing visible through objects and a forest. */
public final class FlyweightExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "A floresta desenha cada PlantedTree, enquanto cartões separados contam Contexts e "
                + "TreeTypes compartilhados. Cada plantio informa CACHE HIT ou CACHE MISS e mostra "
                + "a identidade da instância Flyweight reutilizada.";
    }

    @Override
    public JPanel createComponent() {
        TreeTypeFactory factory = new TreeTypeFactory();
        List<PlantedTree> forest = new ArrayList<>();
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> species = new JComboBox<>(new String[] { "Ipê", "Pinheiro", "Jacarandá" });
        JSpinner quantity = new JSpinner(new SpinnerNumberModel(25, 1, 1000, 1));
        JButton plant = new JButton("Plantar contexts");
        JButton clear = new JButton("Remover contexts");
        controls.add(new JLabel("Espécie:"));
        controls.add(species);
        controls.add(new JLabel("Quantidade:"));
        controls.add(quantity);
        controls.add(plant);
        controls.add(clear);

        ForestView forestView = new ForestView(forest);
        JLabel contextsStatus = ExampleVisualSupport.statusLabel("");
        JLabel typesStatus = ExampleVisualSupport.statusLabel("");
        JPanel contextsCard = ExampleVisualSupport.participantCard(
                "PlantedTree", "CONTEXT — estado extrínseco x/y", contextsStatus);
        JPanel typesCard = ExampleVisualSupport.participantCard(
                "TreeType", "FLYWEIGHT — estado intrínseco", typesStatus);
        JPanel cards = new JPanel(new GridLayout(2, 1, 0, 8));
        cards.add(contextsCard);
        cards.add(typesCard);

        JSplitPane forestAndCounts = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, forestView, cards);
        forestAndCounts.setResizeWeight(0.68);
        forestAndCounts.setDividerLocation(470);
        forestAndCounts.setBorder(null);
        JTextArea log = ExampleVisualSupport.eventLog(7);
        log.setText("OPERAÇÕES DA FLYWEIGHT FACTORY\nPlante árvores para observar o cache.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                forestAndCounts, new JScrollPane(log));
        visualization.setResizeWeight(0.70);
        visualization.setDividerLocation(320);
        visualization.setBorder(null);

        Runnable refreshCounts = () -> {
            ExampleVisualSupport.setCardState(contextsCard, contextsStatus, VisualState.ACTIVE,
                    "Objetos leves criados: " + forest.size()
                    + "<br>Cada um guarda somente x, y e uma referência");
            ExampleVisualSupport.setCardState(typesCard, typesStatus, VisualState.SUCCESS,
                    "Objetos compartilhados no cache: " + factory.getCachedTypeCount()
                    + "<br>Espécie, cor e textura ficam aqui");
            forestView.repaint();
        };

        plant.addActionListener(event -> {
            String selected = (String) species.getSelectedItem();
            int cacheBefore = factory.getCachedTypeCount();
            TreeType type = treeType(factory, selected);
            boolean cacheHit = factory.getCachedTypeCount() == cacheBefore;
            int amount = (Integer) quantity.getValue();
            for (int index = 0; index < amount; index++) {
                int position = forest.size();
                forest.add(new PlantedTree(position % 50, position / 50, type));
            }
            long sharingThisInstance = forest.stream().filter(tree -> tree.getType() == type).count();
            refreshCounts.run();
            ExampleVisualSupport.setCardState(typesCard, typesStatus,
                    cacheHit ? VisualState.SUCCESS : VisualState.WARNING,
                    (cacheHit ? "CACHE HIT — instância reutilizada" : "CACHE MISS — instância criada")
                    + "<br>" + identity(type) + "<br>Compartilhada por "
                    + sharingThisInstance + " context(s)");
            log.append("\n\n" + selected + " × " + amount + "\n1. Factory consultou a chave"
                    + " [espécie|cor|textura]\n2. " + (cacheHit
                            ? "Encontrou e devolveu o mesmo TreeType"
                            : "Não encontrou e criou um único TreeType")
                    + "\n3. Criou " + amount + " PlantedTree apontando para " + identity(type));
            log.setCaretPosition(log.getDocument().getLength());
        });

        clear.addActionListener(event -> {
            forest.clear();
            refreshCounts.run();
            log.append("\n\nContexts removidos. O cache preserva "
                    + factory.getCachedTypeCount() + " TreeType(s) para reutilização.");
            log.setCaretPosition(log.getDocument().getLength());
        });

        refreshCounts.run();
        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }

    private TreeType treeType(TreeTypeFactory factory, String species) {
        if ("Ipê".equals(species)) {
            return factory.getTreeType("Ipê", "amarelo", "casca rugosa");
        }
        if ("Pinheiro".equals(species)) {
            return factory.getTreeType("Pinheiro", "verde", "casca escamada");
        }
        return factory.getTreeType("Jacarandá", "roxo", "casca acinzentada");
    }

    private String identity(TreeType type) {
        return type.getClass().getSimpleName() + "@"
                + Integer.toHexString(System.identityHashCode(type));
    }

    private static final class ForestView extends JComponent {
        private static final long serialVersionUID = 1L;
        private final List<PlantedTree> forest;

        ForestView(List<PlantedTree> forest) {
            this.forest = forest;
            setPreferredSize(new Dimension(460, 300));
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(232, 245, 233));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(new Color(93, 64, 55));
            int columns = Math.max(1, (getWidth() - 20) / 18);
            int capacity = columns * Math.max(1, (getHeight() - 35) / 20);
            int visible = Math.min(forest.size(), capacity);
            for (int index = 0; index < visible; index++) {
                int x = 10 + (index % columns) * 18;
                int y = 18 + (index / columns) * 20;
                PlantedTree tree = forest.get(index);
                g.setColor(new Color(93, 64, 55));
                g.fillRect(x + 6, y + 7, 3, 8);
                g.setColor(treeColor(tree.getType().getSpecies()));
                g.fillOval(x, y, 15, 13);
            }
            g.setColor(new Color(46, 125, 50));
            g.drawString("Floresta: " + forest.size() + " contexts desenhados", 10, getHeight() - 8);
            if (forest.size() > visible) {
                g.drawString("(visualização limitada; " + (forest.size() - visible) + " adicionais)",
                        210, getHeight() - 8);
            }
            g.dispose();
        }

        private Color treeColor(String species) {
            if ("Ipê".equals(species)) return new Color(255, 193, 7);
            if ("Jacarandá".equals(species)) return new Color(126, 87, 194);
            return new Color(46, 125, 50);
        }
    }
}
