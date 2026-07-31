package designpatterns.gof.creational.factorymethod.example;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.creational.factorymethod.implementation.EmailNotificationCreator;
import designpatterns.gof.creational.factorymethod.implementation.NotificationCreator;
import designpatterns.gof.creational.factorymethod.implementation.SmsNotificationCreator;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client of the Factory Method implementation. */
public final class FactoryMethodExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "NotificationCreator contém o fluxo comum notify() e declara o factory method "
                + "createNotification().\nEmailNotificationCreator e SmsNotificationCreator "
                + "sobrescrevem apenas a criação do produto. A tela escolhe o creator e utiliza "
                + "o mesmo fluxo para qualquer canal.";
    }

    @Override
    public JPanel createComponent() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        JComboBox<String> channel = new JComboBox<>(new String[] { "E-mail", "SMS" });
        JTextField recipient = new JTextField("aluno@exemplo.com");
        JTextField message = new JTextField("Seu estudo foi atualizado!");
        JButton send = new JButton("Enviar notificação");

        form.add(new JLabel("Canal:"));
        form.add(channel);
        form.add(new JLabel("Destinatário:"));
        form.add(recipient);
        form.add(new JLabel("Mensagem:"));
        form.add(message);
        form.add(new JLabel());
        form.add(send);

        JTextArea result = outputArea();
        send.addActionListener(event -> {
            NotificationCreator creator = channel.getSelectedIndex() == 0
                    ? new EmailNotificationCreator()
                    : new SmsNotificationCreator();
            try {
                result.setText(creator.notify(recipient.getText(), message.getText()));
            } catch (IllegalArgumentException exception) {
                result.setText("Não foi possível enviar: " + exception.getMessage());
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(result), BorderLayout.CENTER);
        send.doClick();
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
