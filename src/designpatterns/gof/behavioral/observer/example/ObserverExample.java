package designpatterns.gof.behavioral.observer.example;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;

import designpatterns.gof.behavioral.observer.implementation.CurrentConditionsDisplay;
import designpatterns.gof.behavioral.observer.implementation.StatisticsDisplay;
import designpatterns.gof.behavioral.observer.implementation.WeatherStation;
import designpatterns.gof.ui.example.ExampleVisualSupport;
import designpatterns.gof.ui.example.ExampleVisualSupport.VisualState;
import designpatterns.gof.ui.example.PatternExample;

public final class ObserverExample implements PatternExample {

    @Override
    public String getImplementationExplanation() {
        return "WeatherStation é o Subject e administra inscrições. CurrentConditionsDisplay e "
                + "StatisticsDisplay implementam WeatherObserver.\nO diagrama vivo mostra quem está "
                + "inscrito, qual observer recebeu update() e qual reação cada implementação teve.";
    }

    @Override
    public JPanel createComponent() {
        WeatherStation station = new WeatherStation();
        CurrentConditionsDisplay current = new CurrentConditionsDisplay();
        StatisticsDisplay statistics = new StatisticsDisplay();
        station.attach(current);
        station.attach(statistics);

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JSpinner temperature = new JSpinner(new SpinnerNumberModel(24.0, -50.0, 60.0, 0.5));
        JCheckBox currentEnabled = new JCheckBox("Inscrever condição atual", true);
        JCheckBox statisticsEnabled = new JCheckBox("Inscrever estatísticas", true);
        JButton publish = new JButton("Subject: publicar medição");
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.add(new JLabel("Temperatura °C:"));
        controls.add(temperature);
        controls.add(currentEnabled);
        controls.add(statisticsEnabled);
        controls.add(publish);

        JLabel stationStatus = ExampleVisualSupport.statusLabel("");
        JLabel currentStatus = ExampleVisualSupport.statusLabel("");
        JLabel statisticsStatus = ExampleVisualSupport.statusLabel("");
        JPanel stationCard = ExampleVisualSupport.participantCard(
                "WeatherStation", "SUBJECT / PUBLISHER", stationStatus);
        JPanel currentCard = ExampleVisualSupport.participantCard(
                "CurrentConditionsDisplay", "OBSERVER", currentStatus);
        JPanel statisticsCard = ExampleVisualSupport.participantCard(
                "StatisticsDisplay", "OBSERVER", statisticsStatus);

        ExampleVisualSupport.setCardState(stationCard, stationStatus, VisualState.ACTIVE,
                "Mantém a lista de observers<br>Inscritos: 2");
        ExampleVisualSupport.setCardState(currentCard, currentStatus, VisualState.IDLE,
                "INSCRITO<br>Aguardando update(temperatura)");
        ExampleVisualSupport.setCardState(statisticsCard, statisticsStatus, VisualState.IDLE,
                "INSCRITO<br>Aguardando update(temperatura)");

        JPanel observerCards = new JPanel(new GridLayout(2, 1, 0, 8));
        observerCards.add(currentCard);
        observerCards.add(statisticsCard);
        JPanel diagram = ExampleVisualSupport.horizontalFlow(stationCard,
                ExampleVisualSupport.arrow(
                        "notifyObservers()<br>──────────▶<br>update(temperatura)"),
                observerCards);

        JTextArea log = ExampleVisualSupport.eventLog(9);
        log.setText("LOG DE NOTIFICAÇÕES\nAltere as inscrições ou publique uma medição.\n");
        JSplitPane visualization = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                diagram, new JScrollPane(log));
        visualization.setResizeWeight(0.56);
        visualization.setDividerLocation(245);
        visualization.setBorder(null);

        Runnable updateSubjectCard = () -> ExampleVisualSupport.setCardState(
                stationCard, stationStatus, VisualState.ACTIVE,
                "Mantém a lista de observers<br>Inscritos: " + station.getObserverCount());

        currentEnabled.addActionListener(event -> {
            if (currentEnabled.isSelected()) {
                station.attach(current);
                ExampleVisualSupport.setCardState(currentCard, currentStatus, VisualState.IDLE,
                        "INSCRITO<br>Aguardando próximo update()");
                log.append("\n+ CurrentConditionsDisplay foi inscrito no Subject.");
            } else {
                station.detach(current);
                ExampleVisualSupport.setCardState(currentCard, currentStatus, VisualState.SKIPPED,
                        "NÃO INSCRITO<br>Não receberá notificações");
                log.append("\n− CurrentConditionsDisplay foi removido do Subject.");
            }
            updateSubjectCard.run();
        });

        statisticsEnabled.addActionListener(event -> {
            if (statisticsEnabled.isSelected()) {
                station.attach(statistics);
                ExampleVisualSupport.setCardState(statisticsCard, statisticsStatus, VisualState.IDLE,
                        "INSCRITO<br>Aguardando próximo update()");
                log.append("\n+ StatisticsDisplay foi inscrito no Subject.");
            } else {
                station.detach(statistics);
                ExampleVisualSupport.setCardState(statisticsCard, statisticsStatus, VisualState.SKIPPED,
                        "NÃO INSCRITO<br>Não receberá notificações");
                log.append("\n− StatisticsDisplay foi removido do Subject.");
            }
            updateSubjectCard.run();
        });

        int[] eventNumber = { 0 };
        publish.addActionListener(event -> {
            double value = ((Number) temperature.getValue()).doubleValue();
            eventNumber[0]++;
            station.setTemperature(value);
            ExampleVisualSupport.setCardState(stationCard, stationStatus, VisualState.SUCCESS,
                    String.format("EVENTO #%d publicado<br>Temperatura: %.1f °C<br>Notificando %d observer(s)",
                            eventNumber[0], value, station.getObserverCount()));

            StringBuilder eventLog = new StringBuilder("\n\nEVENTO #").append(eventNumber[0])
                    .append(" — WeatherStation.setTemperature(").append(value).append(")\n")
                    .append("1. O Subject atualizou seu estado.\n")
                    .append("2. O Subject percorreu ").append(station.getObserverCount())
                    .append(" observer(s) inscrito(s).\n");

            if (currentEnabled.isSelected()) {
                ExampleVisualSupport.setCardState(currentCard, currentStatus, VisualState.SUCCESS,
                        "NOTIFICADO: update(" + value + ")<br>Reação: " + current.getDisplayText());
                eventLog.append("3. → CurrentConditionsDisplay.update(").append(value).append(")\n");
            } else {
                ExampleVisualSupport.setCardState(currentCard, currentStatus, VisualState.SKIPPED,
                        "IGNORADO<br>Não estava na lista do Subject");
                eventLog.append("3. × CurrentConditionsDisplay não foi chamado.\n");
            }
            if (statisticsEnabled.isSelected()) {
                ExampleVisualSupport.setCardState(statisticsCard, statisticsStatus, VisualState.SUCCESS,
                        "NOTIFICADO: update(" + value + ")<br>Reação: " + statistics.getDisplayText());
                eventLog.append("4. → StatisticsDisplay.update(").append(value).append(")\n");
            } else {
                ExampleVisualSupport.setCardState(statisticsCard, statisticsStatus, VisualState.SKIPPED,
                        "IGNORADO<br>Não estava na lista do Subject");
                eventLog.append("4. × StatisticsDisplay não foi chamado.\n");
            }
            log.append(eventLog.toString());
            log.setCaretPosition(log.getDocument().getLength());
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(visualization, BorderLayout.CENTER);
        return panel;
    }
}
