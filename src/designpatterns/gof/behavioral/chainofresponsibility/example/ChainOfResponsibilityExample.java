package designpatterns.gof.behavioral.chainofresponsibility.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.behavioral.chainofresponsibility.implementation.BasicSupportHandler;
import designpatterns.gof.behavioral.chainofresponsibility.implementation.ManagementSupportHandler;
import designpatterns.gof.behavioral.chainofresponsibility.implementation.RequestLevel;
import designpatterns.gof.behavioral.chainofresponsibility.implementation.SupportHandler;
import designpatterns.gof.behavioral.chainofresponsibility.implementation.SupportRequest;
import designpatterns.gof.behavioral.chainofresponsibility.implementation.TechnicalSupportHandler;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

public final class ChainOfResponsibilityExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "SupportHandler encadeia os setores. Os cartões mostram quais handlers foram "
                + "visitados, quais encaminharam e qual encerrou a solicitação. Assim, o caminho "
                + "real da requisição fica visível, não apenas o resultado final.";
    }

    @Override
    public JPanel createComponent() {
        SupportHandler first = new BasicSupportHandler();
        first.setNext(new TechnicalSupportHandler()).setNext(new ManagementSupportHandler());

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<RequestLevel> level = new JComboBox<>(RequestLevel.values());
        JTextField description = new JTextField("Preciso redefinir minha senha", 25);
        JButton submit = new JButton("Enviar ao primeiro handler");
        controls.add(new JLabel("Nível:"));
        controls.add(level);
        controls.add(new JLabel("Solicitação:"));
        controls.add(description);
        controls.add(submit);

        JLabel basicStatus = ExampleVisualSupport.statusLabel("");
        JLabel technicalStatus = ExampleVisualSupport.statusLabel("");
        JLabel managementStatus = ExampleVisualSupport.statusLabel("");
        JPanel basicCard = ExampleVisualSupport.participantCard(
                "Atendimento básico", "HANDLER #1 — BASIC", basicStatus);
        JPanel technicalCard = ExampleVisualSupport.participantCard(
                "Suporte técnico", "HANDLER #2 — TECHNICAL", technicalStatus);
        JPanel managementCard = ExampleVisualSupport.participantCard(
                "Gerência", "HANDLER #3 — CRITICAL", managementStatus);
        resetCards(basicCard, basicStatus, technicalCard, technicalStatus,
                managementCard, managementStatus);

        JPanel chain = ExampleVisualSupport.horizontalFlow(basicCard,
                ExampleVisualSupport.arrow("next<br>────▶"), technicalCard,
                ExampleVisualSupport.arrow("next<br>────▶"), managementCard);

        JTextArea log = ExampleVisualSupport.eventLog(9);
        log.setText("CAMINHO DA REQUISIÇÃO\nEscolha o nível e envie para iniciar no Handler #1.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                chain, new JScrollPane(log));
        visualization.setResizeWeight(0.55);
        visualization.setDividerLocation(220);
        visualization.setBorder(null);

        submit.addActionListener(event -> {
            try {
                RequestLevel selected = (RequestLevel) level.getSelectedItem();
                SupportRequest request = new SupportRequest(selected, description.getText());
                resetCards(basicCard, basicStatus, technicalCard, technicalStatus,
                        managementCard, managementStatus);

                if (selected == RequestLevel.BASIC) {
                    ExampleVisualSupport.setCardState(basicCard, basicStatus, VisualState.SUCCESS,
                            "VISITADO<br>canHandle() = true<br>Solicitação resolvida aqui");
                } else {
                    ExampleVisualSupport.setCardState(basicCard, basicStatus, VisualState.WARNING,
                            "VISITADO<br>canHandle() = false<br>Encaminhou para next");
                    if (selected == RequestLevel.TECHNICAL) {
                        ExampleVisualSupport.setCardState(technicalCard, technicalStatus,
                                VisualState.SUCCESS,
                                "VISITADO<br>canHandle() = true<br>Solicitação resolvida aqui");
                    } else {
                        ExampleVisualSupport.setCardState(technicalCard, technicalStatus,
                                VisualState.WARNING,
                                "VISITADO<br>canHandle() = false<br>Encaminhou para next");
                        ExampleVisualSupport.setCardState(managementCard, managementStatus,
                                VisualState.SUCCESS,
                                "VISITADO<br>canHandle() = true<br>Solicitação resolvida aqui");
                    }
                }
                log.setText("REQUISIÇÃO: [" + selected + "] " + request.getDescription()
                        + "\n\nTRACE PRODUZIDO PELA CADEIA\n" + first.handle(request)
                        + "\n\nObserve: o cliente chamou somente o Handler #1.");
            } catch (IllegalArgumentException exception) {
                log.setText("Solicitação inválida: " + exception.getMessage());
            }
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }

    private void resetCards(JPanel basicCard, JLabel basicStatus, JPanel technicalCard,
            JLabel technicalStatus, JPanel managementCard, JLabel managementStatus) {
        ExampleVisualSupport.setCardState(basicCard, basicStatus, VisualState.IDLE,
                "AGUARDANDO<br>Primeiro elo da cadeia");
        ExampleVisualSupport.setCardState(technicalCard, technicalStatus, VisualState.SKIPPED,
                "NÃO VISITADO");
        ExampleVisualSupport.setCardState(managementCard, managementStatus, VisualState.SKIPPED,
                "NÃO VISITADO");
    }
}
