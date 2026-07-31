package designpatterns.gof.structural.facade.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import designpatterns.gof.structural.facade.implementation.HomeTheaterFacade;
import designpatterns.gof.structural.facade.implementation.Projector;
import designpatterns.gof.structural.facade.implementation.SoundSystem;
import designpatterns.gof.structural.facade.implementation.StreamingPlayer;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

/** Interactive client that reveals the subsystem work hidden by a facade call. */
public final class FacadeExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "O cliente faz uma única chamada ao HomeTheaterFacade. O cartão da facade e os três "
                + "cartões de subsistema mostram a sequência coordenada que essa interface simples "
                + "esconde, tanto para iniciar quanto para encerrar a sessão.";
    }

    @Override
    public JPanel createComponent() {
        Projector projector = new Projector();
        SoundSystem sound = new SoundSystem();
        StreamingPlayer player = new StreamingPlayer();
        HomeTheaterFacade facade = new HomeTheaterFacade(projector, sound, player);
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField movie = new JTextField("Design Patterns: O Filme", 22);
        JButton start = new JButton("Client: facade.watchMovie()");
        JButton end = new JButton("Client: facade.endMovie()");
        controls.add(new JLabel("Filme:"));
        controls.add(movie);
        controls.add(start);
        controls.add(end);

        JLabel facadeStatus = ExampleVisualSupport.statusLabel("");
        JLabel projectorStatus = ExampleVisualSupport.statusLabel("");
        JLabel soundStatus = ExampleVisualSupport.statusLabel("");
        JLabel playerStatus = ExampleVisualSupport.statusLabel("");
        JPanel facadeCard = ExampleVisualSupport.participantCard(
                "HomeTheaterFacade", "FACADE — interface de alto nível", facadeStatus);
        JPanel projectorCard = ExampleVisualSupport.participantCard(
                "Projector", "SUBSYSTEM", projectorStatus);
        JPanel soundCard = ExampleVisualSupport.participantCard(
                "SoundSystem", "SUBSYSTEM", soundStatus);
        JPanel playerCard = ExampleVisualSupport.participantCard(
                "StreamingPlayer", "SUBSYSTEM", playerStatus);
        showStopped(facadeCard, facadeStatus, projectorCard, projectorStatus,
                soundCard, soundStatus, playerCard, playerStatus);

        JPanel subsystems = new JPanel(new GridLayout(3, 1, 0, 6));
        subsystems.add(projectorCard);
        subsystems.add(soundCard);
        subsystems.add(playerCard);
        JPanel diagram = ExampleVisualSupport.horizontalFlow(facadeCard,
                ExampleVisualSupport.arrow(
                        "coordena em ordem<br>──────────▶<br>3 subsistemas especializados"),
                subsystems);

        JTextArea log = ExampleVisualSupport.eventLog(8);
        log.setText("ORQUESTRAÇÃO OCULTA PELA FACADE\nA sessão está parada.");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.66);
        visualization.setDividerLocation(300);
        visualization.setBorder(null);

        start.addActionListener(event -> {
            try {
                String result = facade.watchMovie(movie.getText());
                ExampleVisualSupport.setCardState(facadeCard, facadeStatus, VisualState.ACTIVE,
                        "RECEBEU UMA CHAMADA<br>watchMovie(\"" + movie.getText()
                        + "\")<br>Executou 3 etapas");
                ExampleVisualSupport.setCardState(projectorCard, projectorStatus, VisualState.SUCCESS,
                        "1. turnOn()<br>Estado: ligado");
                ExampleVisualSupport.setCardState(soundCard, soundStatus, VisualState.SUCCESS,
                        "2. turnOn(35)<br>Volume: " + sound.getVolume());
                ExampleVisualSupport.setCardState(playerCard, playerStatus, VisualState.SUCCESS,
                        "3. play(filme)<br>Reprodução ativa");
                log.setText("CLIENTE CHAMOU SOMENTE: facade.watchMovie()\n\n" + result
                        + "\n\nA ordem e as referências dos subsistemas pertencem à Facade.");
            } catch (IllegalArgumentException exception) {
                log.setText(exception.getMessage());
            }
        });
        end.addActionListener(event -> {
            String result = facade.endMovie();
            showStopped(facadeCard, facadeStatus, projectorCard, projectorStatus,
                    soundCard, soundStatus, playerCard, playerStatus);
            ExampleVisualSupport.setCardState(facadeCard, facadeStatus, VisualState.WARNING,
                    "RECEBEU UMA CHAMADA<br>endMovie()<br>Executou 3 etapas inversas");
            log.setText("CLIENTE CHAMOU SOMENTE: facade.endMovie()\n\n" + result);
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }

    private void showStopped(JPanel facadeCard, JLabel facadeStatus, JPanel projectorCard,
            JLabel projectorStatus, JPanel soundCard, JLabel soundStatus,
            JPanel playerCard, JLabel playerStatus) {
        ExampleVisualSupport.setCardState(facadeCard, facadeStatus, VisualState.IDLE,
                "API simples:<br>watchMovie() / endMovie()");
        ExampleVisualSupport.setCardState(projectorCard, projectorStatus, VisualState.SKIPPED,
                "Estado: desligado");
        ExampleVisualSupport.setCardState(soundCard, soundStatus, VisualState.SKIPPED,
                "Estado: desligado / volume 0");
        ExampleVisualSupport.setCardState(playerCard, playerStatus, VisualState.SKIPPED,
                "Estado: parado");
    }
}
