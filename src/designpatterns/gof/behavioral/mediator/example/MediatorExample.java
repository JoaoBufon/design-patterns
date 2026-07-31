package designpatterns.gof.behavioral.mediator.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.behavioral.mediator.implementation.ChatRoomMediator;
import designpatterns.gof.behavioral.mediator.implementation.ChatUser;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

public final class MediatorExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "ChatUser conhece apenas o mediator. A visualização destaca o remetente, o mediator "
                + "central e cada destinatário chamado por receive(), deixando explícito que não há "
                + "comunicação direta entre os usuários.";
    }

    @Override
    public JPanel createComponent() {
        ChatRoomMediator mediator = new ChatRoomMediator();
        List<ChatUser> users = List.of(new ChatUser("Ana", mediator),
                new ChatUser("Bruno", mediator), new ChatUser("Carla", mediator));

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> sender = new JComboBox<>(users.stream().map(ChatUser::getName)
                .toArray(String[]::new));
        JTextField message = new JTextField("Olá, equipe!", 22);
        JButton send = new JButton("Enviar ao Mediator");
        controls.add(new JLabel("Remetente:"));
        controls.add(sender);
        controls.add(new JLabel("Mensagem:"));
        controls.add(message);
        controls.add(send);

        JLabel mediatorStatus = ExampleVisualSupport.statusLabel("");
        JPanel mediatorCard = ExampleVisualSupport.participantCard(
                "ChatRoomMediator", "MEDIATOR — centraliza as relações", mediatorStatus);
        ExampleVisualSupport.setCardState(mediatorCard, mediatorStatus, VisualState.ACTIVE,
                "3 colleagues registrados<br>Aguardando ChatUser.send()");

        JLabel[] userStatuses = new JLabel[users.size()];
        JPanel[] userCards = new JPanel[users.size()];
        JPanel usersPanel = new JPanel(new GridLayout(1, users.size(), 8, 0));
        for (int index = 0; index < users.size(); index++) {
            ChatUser user = users.get(index);
            userStatuses[index] = ExampleVisualSupport.statusLabel("");
            userCards[index] = ExampleVisualSupport.participantCard(
                    user.getName(), "COLLEAGUE / ChatUser", userStatuses[index]);
            ExampleVisualSupport.setCardState(userCards[index], userStatuses[index], VisualState.IDLE,
                    "REGISTRADO<br>Caixa de entrada: 0");
            usersPanel.add(userCards[index]);
        }

        JPanel diagram = new JPanel(new BorderLayout(0, 6));
        diagram.add(mediatorCard, BorderLayout.NORTH);
        diagram.add(ExampleVisualSupport.arrow(
                "▲ send(message) do remetente<br>│<br>└── receive(message) para os demais ──▶"),
                BorderLayout.CENTER);
        diagram.add(usersPanel, BorderLayout.SOUTH);

        JTextArea log = ExampleVisualSupport.eventLog(8);
        log.setText("TRANSCRIÇÃO CENTRAL\nNenhuma mensagem enviada.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.68);
        visualization.setDividerLocation(310);
        visualization.setBorder(null);

        send.addActionListener(event -> {
            int senderIndex = sender.getSelectedIndex();
            ChatUser selectedSender = users.get(senderIndex);
            try {
                selectedSender.send(message.getText());
                ExampleVisualSupport.setCardState(mediatorCard, mediatorStatus, VisualState.SUCCESS,
                        "RECEBEU de " + selectedSender.getName()
                        + "<br>Registrou no transcript<br>Distribuiu para "
                        + (users.size() - 1) + " colleagues");
                for (int index = 0; index < users.size(); index++) {
                    ChatUser user = users.get(index);
                    if (index == senderIndex) {
                        ExampleVisualSupport.setCardState(userCards[index], userStatuses[index],
                                VisualState.ACTIVE,
                                "REMETENTE<br>Chamou mediator.send()<br>Não chamou outro usuário");
                    } else {
                        ExampleVisualSupport.setCardState(userCards[index], userStatuses[index],
                                VisualState.SUCCESS,
                                "DESTINATÁRIO<br>receive() foi chamado<br>Inbox: "
                                + user.getInbox().size());
                    }
                }
                log.setText("TRANSCRIÇÃO MANTIDA PELO MEDIATOR\n"
                        + String.join("\n", mediator.getTranscript())
                        + "\n\nFLUXO DA ÚLTIMA MENSAGEM\n1. " + selectedSender.getName()
                        + ".send() → ChatRoomMediator\n2. Mediator registrou a mensagem\n"
                        + "3. Mediator chamou receive() nos outros usuários");
            } catch (IllegalArgumentException exception) {
                log.setText("Mensagem inválida: " + exception.getMessage());
            }
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }
}
