package designpatterns.gof.ui.example;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

/** Small visual vocabulary shared by examples that display participant collaboration. */
public final class ExampleVisualSupport {

    public enum VisualState {
        IDLE(new Color(245, 247, 249), new Color(144, 164, 174)),
        ACTIVE(new Color(227, 242, 253), new Color(30, 136, 229)),
        SUCCESS(new Color(232, 245, 233), new Color(67, 160, 71)),
        SKIPPED(new Color(250, 250, 250), new Color(189, 189, 189)),
        WARNING(new Color(255, 248, 225), new Color(251, 140, 0));

        private final Color background;
        private final Color border;

        VisualState(Color background, Color border) {
            this.background = background;
            this.border = border;
        }
    }

    private ExampleVisualSupport() {
    }

    public static JLabel statusLabel(String text) {
        JLabel label = new JLabel("<html>" + text + "</html>");
        label.setForeground(new Color(55, 71, 79));
        return label;
    }

    public static JPanel participantCard(String title, String role, JLabel status) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel(title);
        float titleSize = title.length() > 18 ? 13f : 15f;
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, titleSize));
        titleLabel.setForeground(new Color(22, 50, 79));
        titleLabel.setToolTipText(title);
        JLabel roleLabel = new JLabel(role);
        roleLabel.setFont(roleLabel.getFont().deriveFont(Font.ITALIC, 12f));
        roleLabel.setForeground(new Color(84, 110, 122));
        roleLabel.setToolTipText(role);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        roleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        status.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(2));
        card.add(roleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(status);
        card.setBorder(cardBorder(VisualState.IDLE));
        card.setBackground(VisualState.IDLE.background);
        return card;
    }

    public static void setCardState(JPanel card, JLabel status, VisualState state, String text) {
        status.setText("<html>" + text + "</html>");
        card.setBackground(state.background);
        card.setBorder(cardBorder(state));
        card.repaint();
    }

    public static JLabel arrow(String text) {
        JLabel arrow = new JLabel("<html><div style='text-align:center'>" + text
                + "</div></html>", SwingConstants.CENTER);
        arrow.setFont(arrow.getFont().deriveFont(Font.BOLD, 13f));
        arrow.setForeground(new Color(69, 90, 100));
        return arrow;
    }

    /** Places participant cards and arrow labels horizontally, reserving less space for arrows. */
    public static JPanel horizontalFlow(Component... components) {
        JPanel flow = new JPanel(new GridBagLayout());
        for (int index = 0; index < components.length; index++) {
            Component component = components[index];
            GridBagConstraints constraints = new GridBagConstraints();
            constraints.gridx = index;
            constraints.gridy = 0;
            constraints.weightx = component instanceof JLabel ? 0.38 : 1.0;
            constraints.weighty = 1.0;
            constraints.fill = GridBagConstraints.BOTH;
            constraints.insets = new Insets(0, 4, 0, 4);
            flow.add(component, constraints);
        }
        return flow;
    }

    public static JTextArea eventLog(int rows) {
        JTextArea log = new JTextArea(rows, 55);
        log.setEditable(false);
        log.setLineWrap(true);
        log.setWrapStyleWord(true);
        log.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        log.setBackground(new Color(250, 250, 250));
        log.setBorder(new EmptyBorder(8, 8, 8, 8));
        return log;
    }

    private static Border cardBorder(VisualState state) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(state.border, 2, true),
                new EmptyBorder(12, 12, 12, 12));
    }
}
