package designpatterns.gof.structural.bridge.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;

import designpatterns.gof.structural.bridge.implementation.AdvancedRemoteControl;
import designpatterns.gof.structural.bridge.implementation.Device;
import designpatterns.gof.structural.bridge.implementation.Radio;
import designpatterns.gof.structural.bridge.implementation.Television;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client showing the abstraction and implementation sides of the bridge. */
public final class BridgeExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "Os cartões separam a hierarquia de abstração da hierarquia de implementação. "
                + "AdvancedRemoteControl permanece igual quando Television é trocada por Radio; "
                + "cada clique atravessa a referência Device que forma a ponte.";
    }

    @Override
    public JPanel createComponent() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> deviceChoice = new JComboBox<>(new String[] { "Televisão", "Rádio" });
        JButton power = new JButton("togglePower()");
        JButton down = new JButton("volumeDown()");
        JButton up = new JButton("volumeUp()");
        JButton mute = new JButton("mute()");
        controls.add(new JLabel("Implementação Device:"));
        controls.add(deviceChoice);
        controls.add(power);
        controls.add(down);
        controls.add(up);
        controls.add(mute);

        Device[] device = { new Television() };
        AdvancedRemoteControl[] remote = { new AdvancedRemoteControl(device[0]) };
        JLabel abstractionStatus = ExampleVisualSupport.statusLabel("");
        JLabel implementationStatus = ExampleVisualSupport.statusLabel("");
        JPanel abstractionCard = ExampleVisualSupport.participantCard(
                "AdvancedRemoteControl", "REFINED ABSTRACTION", abstractionStatus);
        JPanel implementationCard = ExampleVisualSupport.participantCard(
                "Device", "IMPLEMENTOR", implementationStatus);
        ExampleVisualSupport.setCardState(abstractionCard, abstractionStatus, VisualState.ACTIVE,
                "API de alto nível estável<br>toggle, volume e mute");

        JPanel diagram = ExampleVisualSupport.horizontalFlow(abstractionCard,
                ExampleVisualSupport.arrow(
                        "BRIDGE: referência Device<br>────────────▶<br>delega operações"),
                implementationCard);

        JTextArea log = ExampleVisualSupport.eventLog(9);
        log.setText("OPERAÇÕES QUE ATRAVESSAM A PONTE\nA abstração está ligada a Television.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.58);
        visualization.setDividerLocation(250);
        visualization.setBorder(null);

        Runnable showImplementation = () -> ExampleVisualSupport.setCardState(
                implementationCard, implementationStatus, VisualState.SUCCESS,
                "CONCRETA: " + device[0].getClass().getSimpleName() + "<br>"
                + remote[0].status() + "<br>Estado mantido pelo lado Device");
        Consumer<String> showOperation = operation -> {
            ExampleVisualSupport.setCardState(abstractionCard, abstractionStatus, VisualState.ACTIVE,
                    "RECEBEU " + operation + "<br>Não conhece detalhes do aparelho<br>Delegou via Device");
            showImplementation.run();
            log.append("\n" + operation + " → AdvancedRemoteControl → "
                    + device[0].getClass().getSimpleName() + " → " + remote[0].status());
            log.setCaretPosition(log.getDocument().getLength());
        };

        deviceChoice.addActionListener(event -> {
            device[0] = deviceChoice.getSelectedIndex() == 0 ? new Television() : new Radio();
            remote[0] = new AdvancedRemoteControl(device[0]);
            showImplementation.run();
            log.append("\n\nPonte remontada: a mesma AdvancedRemoteControl agora referencia "
                    + device[0].getClass().getSimpleName() + ".");
        });
        power.addActionListener(event -> { remote[0].togglePower(); showOperation.accept("togglePower()"); });
        down.addActionListener(event -> { remote[0].volumeDown(); showOperation.accept("volumeDown()"); });
        up.addActionListener(event -> { remote[0].volumeUp(); showOperation.accept("volumeUp()"); });
        mute.addActionListener(event -> { remote[0].mute(); showOperation.accept("mute()"); });
        showImplementation.run();

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }
}
