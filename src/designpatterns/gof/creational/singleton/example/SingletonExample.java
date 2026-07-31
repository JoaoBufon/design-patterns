package designpatterns.gof.creational.singleton.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;

import designpatterns.gof.creational.singleton.implementation.ApplicationSettings;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client proving that two access points share the same singleton. */
public final class SingletonExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "Dois clientes chamam getInstance(), mas as setas convergem para um único cartão "
                + "ApplicationSettings. A identidade, o tema e o contador tornam visível que a "
                + "escrita feita pela referência A é observada pela referência B.";
    }

    @Override
    public JPanel createComponent() {
        ApplicationSettings firstAccess = ApplicationSettings.getInstance();
        ApplicationSettings secondAccess = ApplicationSettings.getInstance();
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> theme = new JComboBox<>(new String[] { "Claro", "Escuro", "Alto contraste" });
        theme.setSelectedItem(firstAccess.getTheme());
        JButton compare = new JButton("Comparar getInstance()");
        JButton save = new JButton("A: alterar tema");
        JButton read = new JButton("B: ler estado");
        controls.add(new JLabel("Tema:"));
        controls.add(theme);
        controls.add(compare);
        controls.add(save);
        controls.add(read);

        JLabel firstStatus = ExampleVisualSupport.statusLabel("");
        JLabel singletonStatus = ExampleVisualSupport.statusLabel("");
        JLabel secondStatus = ExampleVisualSupport.statusLabel("");
        JPanel firstCard = ExampleVisualSupport.participantCard(
                "Cliente A", "PONTO DE ACESSO #1", firstStatus);
        JPanel singletonCard = ExampleVisualSupport.participantCard(
                "ApplicationSettings", "SINGLETON", singletonStatus);
        JPanel secondCard = ExampleVisualSupport.participantCard(
                "Cliente B", "PONTO DE ACESSO #2", secondStatus);
        ExampleVisualSupport.setCardState(firstCard, firstStatus, VisualState.IDLE,
                "Referência A<br>" + identity(firstAccess));
        ExampleVisualSupport.setCardState(singletonCard, singletonStatus, VisualState.ACTIVE,
                "ÚNICA INSTÂNCIA NA JVM<br>Identidade: " + identity(firstAccess)
                + "<br>Tema atual: " + firstAccess.getTheme());
        ExampleVisualSupport.setCardState(secondCard, secondStatus, VisualState.IDLE,
                "Referência B<br>" + identity(secondAccess));

        JPanel diagram = ExampleVisualSupport.horizontalFlow(firstCard,
                ExampleVisualSupport.arrow("getInstance()<br>────▶"), singletonCard,
                ExampleVisualSupport.arrow("◀────<br>getInstance()"), secondCard);

        JTextArea log = ExampleVisualSupport.eventLog(8);
        log.setText("IDENTIDADE E ESTADO COMPARTILHADO\nUse os três botões da esquerda para acompanhar.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.60);
        visualization.setDividerLocation(260);
        visualization.setBorder(null);

        compare.addActionListener(event -> {
            boolean same = firstAccess == secondAccess;
            ExampleVisualSupport.setCardState(firstCard, firstStatus, VisualState.SUCCESS,
                    "getInstance() → " + identity(firstAccess));
            ExampleVisualSupport.setCardState(secondCard, secondStatus, VisualState.SUCCESS,
                    "getInstance() → " + identity(secondAccess));
            log.setText("COMPARAÇÃO POR IDENTIDADE (==)\nA: " + identity(firstAccess)
                    + "\nB: " + identity(secondAccess) + "\nResultado: " + same
                    + "\n\nAs duas chamadas retornaram exatamente o mesmo endereço lógico.");
        });
        save.addActionListener(event -> {
            String selectedTheme = (String) theme.getSelectedItem();
            firstAccess.setTheme(selectedTheme);
            ExampleVisualSupport.setCardState(firstCard, firstStatus, VisualState.ACTIVE,
                    "ESCREVEU pela referência A<br>setTheme(\"" + selectedTheme + "\")");
            updateSingletonCard(singletonCard, singletonStatus, firstAccess);
            ExampleVisualSupport.setCardState(secondCard, secondStatus, VisualState.IDLE,
                    "Ainda não leu<br>A referência continua " + identity(secondAccess));
            log.setText("Cliente A alterou o objeto compartilhado.\n"
                    + "Agora clique em “B: ler estado” para observar pela outra referência.");
        });
        read.addActionListener(event -> {
            ExampleVisualSupport.setCardState(secondCard, secondStatus, VisualState.SUCCESS,
                    "LEU pela referência B<br>getTheme() → " + secondAccess.getTheme()
                    + "<br>Alterações → " + secondAccess.getUpdateCount());
            updateSingletonCard(singletonCard, singletonStatus, secondAccess);
            log.append("\n\nCliente B leu o mesmo estado: tema=" + secondAccess.getTheme()
                    + ", alterações=" + secondAccess.getUpdateCount() + ".");
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }

    private void updateSingletonCard(JPanel card, JLabel status, ApplicationSettings settings) {
        ExampleVisualSupport.setCardState(card, status, VisualState.SUCCESS,
                "ÚNICA INSTÂNCIA NA JVM<br>Identidade: " + identity(settings)
                + "<br>Tema: " + settings.getTheme()
                + "<br>Alterações: " + settings.getUpdateCount());
    }

    private String identity(ApplicationSettings settings) {
        return settings.getClass().getSimpleName() + "@"
                + Integer.toHexString(System.identityHashCode(settings));
    }
}
