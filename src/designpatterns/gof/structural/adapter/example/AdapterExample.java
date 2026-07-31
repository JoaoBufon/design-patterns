package designpatterns.gof.structural.adapter.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;

import designpatterns.gof.structural.adapter.implementation.LegacyPaymentAdapter;
import designpatterns.gof.structural.adapter.implementation.LegacyPaymentService;
import designpatterns.gof.structural.adapter.implementation.PaymentProcessor;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client that displays the contract translation performed by the adapter. */
public final class AdapterExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "A tela mostra Client, Adapter e Adaptee separadamente. A chamada moderna em reais "
                + "entra pelo Target, o Adapter converte dados e nome da operação, e o serviço "
                + "legado recebe centavos sem sofrer qualquer alteração.";
    }

    @Override
    public JPanel createComponent() {
        LegacyPaymentService service = new LegacyPaymentService();
        PaymentProcessor processor = new LegacyPaymentAdapter(service);
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JSpinner amount = new JSpinner(new SpinnerNumberModel(49.90, 0.01, 100000.0, 1.0));
        JButton pay = new JButton("Client: processPayment(reais)");
        controls.add(new JLabel("Valor em reais: R$"));
        controls.add(amount);
        controls.add(pay);

        JLabel clientStatus = ExampleVisualSupport.statusLabel("");
        JLabel adapterStatus = ExampleVisualSupport.statusLabel("");
        JLabel adapteeStatus = ExampleVisualSupport.statusLabel("");
        JPanel clientCard = ExampleVisualSupport.participantCard(
                "Checkout", "CLIENT — espera PaymentProcessor", clientStatus);
        JPanel adapterCard = ExampleVisualSupport.participantCard(
                "LegacyPaymentAdapter", "ADAPTER — implementa Target", adapterStatus);
        JPanel adapteeCard = ExampleVisualSupport.participantCard(
                "LegacyPaymentService", "ADAPTEE — API incompatível", adapteeStatus);
        ExampleVisualSupport.setCardState(clientCard, clientStatus, VisualState.IDLE,
                "Contrato esperado:<br>processPayment(double reais)");
        ExampleVisualSupport.setCardState(adapterCard, adapterStatus, VisualState.IDLE,
                "Aguardando uma chamada pelo Target");
        ExampleVisualSupport.setCardState(adapteeCard, adapteeStatus, VisualState.SKIPPED,
                "Contrato disponível:<br>executeTransaction(int centavos)");

        JPanel diagram = ExampleVisualSupport.horizontalFlow(clientCard,
                ExampleVisualSupport.arrow("Target<br>────▶"), adapterCard,
                ExampleVisualSupport.arrow("traduz para<br>API legada<br>────▶"), adapteeCard);

        JTextArea log = ExampleVisualSupport.eventLog(8);
        log.setText("TRADUÇÃO DE CONTRATOS\nO cliente ainda não realizou um pagamento.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.60);
        visualization.setDividerLocation(260);
        visualization.setBorder(null);

        pay.addActionListener(event -> {
            try {
                double value = ((Number) amount.getValue()).doubleValue();
                long cents = Math.round(value * 100);
                ExampleVisualSupport.setCardState(clientCard, clientStatus, VisualState.ACTIVE,
                        "CHAMOU PELO TARGET<br>processPayment(" + value + ")<br>Unidade: reais");
                ExampleVisualSupport.setCardState(adapterCard, adapterStatus, VisualState.WARNING,
                        "TRADUZIU A CHAMADA<br>double reais → int centavos<br>"
                        + value + " → " + cents);
                String receipt = processor.processPayment(value);
                ExampleVisualSupport.setCardState(adapteeCard, adapteeStatus, VisualState.SUCCESS,
                        "RECEBEU API LEGADA<br>executeTransaction()<br>Valor: "
                        + cents + " centavos");
                log.setText("1. Checkout depende somente de PaymentProcessor.\n"
                        + "2. LegacyPaymentAdapter recebeu " + value + " reais.\n"
                        + "3. Adapter converteu para " + cents + " centavos.\n"
                        + "4. LegacyPaymentService executou seu contrato original.\n\nRESULTADO\n"
                        + receipt);
            } catch (IllegalArgumentException | ArithmeticException exception) {
                ExampleVisualSupport.setCardState(adapterCard, adapterStatus, VisualState.WARNING,
                        "VALIDAÇÃO INTERROMPEU A ADAPTAÇÃO<br>" + exception.getMessage());
                log.setText("Pagamento recusado: " + exception.getMessage());
            }
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }
}
