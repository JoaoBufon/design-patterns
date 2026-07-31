package designpatterns.gof.structural.proxy.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.structural.proxy.implementation.ImageProxy;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client that makes virtual-proxy lazy loading visible. */
public final class ProxyExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "Client, ImageProxy e RealImage aparecem como participantes separados. A primeira "
                + "chamada display() cria o objeto caro; chamadas seguintes atravessam o mesmo proxy "
                + "e reutilizam o RealImage já armazenado.";
    }

    @Override
    public JPanel createComponent() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField file = new JTextField("diagrama-gof.png", 20);
        JButton create = new JButton("Criar somente ImageProxy");
        JButton display = new JButton("Client: display()");
        controls.add(new JLabel("Arquivo:"));
        controls.add(file);
        controls.add(create);
        controls.add(display);

        ImageProxy[] proxy = { null };
        int[] displayCount = { 0 };
        JLabel clientStatus = ExampleVisualSupport.statusLabel("");
        JLabel proxyStatus = ExampleVisualSupport.statusLabel("");
        JLabel realStatus = ExampleVisualSupport.statusLabel("");
        JPanel clientCard = ExampleVisualSupport.participantCard(
                "Visualizador", "CLIENT — usa interface Image", clientStatus);
        JPanel proxyCard = ExampleVisualSupport.participantCard(
                "ImageProxy", "PROXY — controla o acesso", proxyStatus);
        JPanel realCard = ExampleVisualSupport.participantCard(
                "RealImage", "REAL SUBJECT — objeto caro", realStatus);
        resetCards(clientCard, clientStatus, proxyCard, proxyStatus, realCard, realStatus);

        JPanel diagram = ExampleVisualSupport.horizontalFlow(clientCard,
                ExampleVisualSupport.arrow("Image.display()<br>────▶"), proxyCard,
                ExampleVisualSupport.arrow("lazy load / delega<br>────▶"), realCard);

        JTextArea log = ExampleVisualSupport.eventLog(8);
        log.setText("CICLO DO VIRTUAL PROXY\nCrie o substituto sem carregar a imagem real.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.60);
        visualization.setDividerLocation(260);
        visualization.setBorder(null);

        create.addActionListener(event -> {
            try {
                proxy[0] = new ImageProxy(file.getText().trim());
                displayCount[0] = 0;
                ExampleVisualSupport.setCardState(clientCard, clientStatus, VisualState.IDLE,
                        "Recebeu um Image<br>Não sabe que é um proxy");
                ExampleVisualSupport.setCardState(proxyCard, proxyStatus, VisualState.ACTIVE,
                        "CRIADO COM METADADO BARATO<br>fileName = " + file.getText().trim()
                        + "<br>realImage = null");
                ExampleVisualSupport.setCardState(realCard, realStatus, VisualState.SKIPPED,
                        "AINDA NÃO EXISTE<br>Nenhum custo de carregamento");
                log.setText("1. new ImageProxy(arquivo) foi executado.\n"
                        + "2. RealImage não foi criada.\n"
                        + "3. O cliente já possui um objeto compatível com Image.");
            } catch (IllegalArgumentException exception) {
                log.setText(exception.getMessage());
            }
        });
        display.addActionListener(event -> {
            if (proxy[0] == null) {
                log.setText("Crie o proxy antes de solicitar display().");
                return;
            }
            boolean wasLoaded = proxy[0].isLoaded();
            String result = proxy[0].display();
            displayCount[0]++;
            ExampleVisualSupport.setCardState(clientCard, clientStatus, VisualState.ACTIVE,
                    "CHAMADA #" + displayCount[0] + "<br>Image.display()<br>Mesmo contrato sempre");
            ExampleVisualSupport.setCardState(proxyCard, proxyStatus,
                    wasLoaded ? VisualState.SUCCESS : VisualState.WARNING,
                    wasLoaded ? "CACHE INTERNO PRESENTE<br>Delegou imediatamente"
                            : "PRIMEIRO ACESSO<br>Detectou null e criou RealImage");
            ExampleVisualSupport.setCardState(realCard, realStatus, VisualState.SUCCESS,
                    "OBJETO REAL CARREGADO<br>display() executado<br>Será reutilizado depois");
            log.append("\n\nCHAMADA #" + displayCount[0] + "\n"
                    + (wasLoaded ? "1. Proxy encontrou RealImage já armazenada."
                            : "1. Proxy encontrou realImage == null.\n2. Criou RealImage uma única vez.")
                    + "\n3. Proxy delegou display() ao Real Subject.\n" + result);
            log.setCaretPosition(log.getDocument().getLength());
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }

    private void resetCards(JPanel clientCard, JLabel clientStatus, JPanel proxyCard,
            JLabel proxyStatus, JPanel realCard, JLabel realStatus) {
        ExampleVisualSupport.setCardState(clientCard, clientStatus, VisualState.IDLE,
                "Aguardando uma referência Image");
        ExampleVisualSupport.setCardState(proxyCard, proxyStatus, VisualState.SKIPPED,
                "Ainda não criado");
        ExampleVisualSupport.setCardState(realCard, realStatus, VisualState.SKIPPED,
                "Ainda não criado");
    }
}
