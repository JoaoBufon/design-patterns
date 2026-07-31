package designpatterns.gof.behavioral.state.example;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;

import designpatterns.gof.behavioral.state.implementation.TrafficLight;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

public final class StateExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "TrafficLight delega change() ao objeto State atual. O semáforo visual, o cartão do "
                + "Context e o cartão do State mudam juntos, mostrando que a mesma chamada passa a "
                + "ser atendida por RedState, GreenState ou YellowState.";
    }

    @Override
    public JPanel createComponent() {
        TrafficLight trafficLight = new TrafficLight();
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton change = new JButton("Context.change() — avançar");
        JButton cycle = new JButton("Executar ciclo completo");
        controls.add(new JLabel("Chame sempre a mesma operação:"));
        controls.add(change);
        controls.add(cycle);

        TrafficLightView lightView = new TrafficLightView();
        JLabel contextStatus = ExampleVisualSupport.statusLabel("");
        JLabel stateStatus = ExampleVisualSupport.statusLabel("");
        JPanel contextCard = ExampleVisualSupport.participantCard(
                "TrafficLight", "CONTEXT", contextStatus);
        JPanel stateCard = ExampleVisualSupport.participantCard(
                "TrafficLightState", "STATE ATUAL", stateStatus);

        JPanel collaboration = ExampleVisualSupport.horizontalFlow(lightView, contextCard,
                ExampleVisualSupport.arrow("change()<br>────────▶<br>state.change(context)"), stateCard);

        JTextArea log = ExampleVisualSupport.eventLog(8);
        log.setText("TRANSIÇÕES\nEstado inicial criado: RedState");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                collaboration, new JScrollPane(log));
        visualization.setResizeWeight(0.64);
        visualization.setDividerLocation(280);
        visualization.setBorder(null);

        Runnable refresh = () -> {
            String stateName = trafficLight.getStateName();
            lightView.setActiveState(stateName);
            ExampleVisualSupport.setCardState(contextCard, contextStatus, VisualState.ACTIVE,
                    "Guarda uma referência State<br>API usada pelo cliente: change()<br>"
                    + trafficLight.getStatus());
            ExampleVisualSupport.setCardState(stateCard, stateStatus, stateVisualState(stateName),
                    "OBJETO CONCRETO: " + concreteState(stateName) + "<br>Comportamento: "
                    + instruction(trafficLight.getStatus()) + "<br>Próximo: " + nextState(stateName));
        };

        int[] transition = { 0 };
        Runnable advance = () -> {
            String previous = trafficLight.getStateName();
            trafficLight.change();
            transition[0]++;
            refresh.run();
            ExampleVisualSupport.setCardState(contextCard, contextStatus, VisualState.SUCCESS,
                    "change() recebido<br>Delegou para " + previous
                    + " via " + concreteState(previous) + ".change(this)<br>Referência substituída");
            log.append("\n" + transition[0] + ". TrafficLight.change() delegou para "
                    + concreteState(previous) + " → contexto agora contém "
                    + concreteState(trafficLight.getStateName()));
            log.setCaretPosition(log.getDocument().getLength());
        };
        change.addActionListener(event -> advance.run());
        cycle.addActionListener(event -> { advance.run(); advance.run(); advance.run(); });
        refresh.run();

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }

    private VisualState stateVisualState(String stateName) {
        return "Amarelo".equals(stateName) ? VisualState.WARNING : VisualState.SUCCESS;
    }

    private String instruction(String status) {
        int separator = status.indexOf(" — ");
        return separator < 0 ? status : status.substring(separator + 3);
    }

    private String nextState(String stateName) {
        if ("Vermelho".equals(stateName)) return "GreenState";
        if ("Verde".equals(stateName)) return "YellowState";
        return "RedState";
    }

    private String concreteState(String stateName) {
        if ("Vermelho".equals(stateName)) return "RedState";
        if ("Verde".equals(stateName)) return "GreenState";
        return "YellowState";
    }

    private static final class TrafficLightView extends JComponent {
        private static final long serialVersionUID = 1L;
        private String activeState = "Vermelho";

        TrafficLightView() {
            setPreferredSize(new Dimension(145, 260));
        }

        void setActiveState(String activeState) {
            this.activeState = activeState;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int boxWidth = Math.min(105, getWidth() - 20);
            int boxHeight = Math.min(245, getHeight() - 10);
            int x = (getWidth() - boxWidth) / 2;
            int y = (getHeight() - boxHeight) / 2;
            g.setColor(new Color(45, 45, 48));
            g.fillRoundRect(x, y, boxWidth, boxHeight, 22, 22);
            drawLight(g, x, y + 16, boxWidth, new Color(229, 57, 53), "Vermelho");
            drawLight(g, x, y + 88, boxWidth, new Color(255, 193, 7), "Amarelo");
            drawLight(g, x, y + 160, boxWidth, new Color(67, 160, 71), "Verde");
            g.dispose();
        }

        private void drawLight(Graphics2D g, int x, int y, int boxWidth, Color color, String state) {
            int diameter = 58;
            int lightX = x + (boxWidth - diameter) / 2;
            g.setColor(state.equals(activeState) ? color : new Color(85, 85, 88));
            g.fillOval(lightX, y, diameter, diameter);
            if (state.equals(activeState)) {
                g.setColor(color.brighter());
                g.drawOval(lightX - 2, y - 2, diameter + 4, diameter + 4);
            }
        }
    }
}
