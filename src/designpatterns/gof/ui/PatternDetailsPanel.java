package designpatterns.gof.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.util.Optional;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JEditorPane;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import designpatterns.gof.ui.example.PatternExample;
import designpatterns.gof.ui.example.PatternExampleRegistry;

/** Destination screen updated whenever the user chooses an item in the menu. */
public final class PatternDetailsPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private final DocumentationLoader documentationLoader;
    private final PatternExampleRegistry exampleRegistry;
    private final JLabel title = new JLabel();
    private final JLabel category = new JLabel();
    private final JTabbedPane tabs = new JTabbedPane();

    public PatternDetailsPanel(DocumentationLoader documentationLoader,
            PatternExampleRegistry exampleRegistry) {
        this.documentationLoader = documentationLoader;
        this.exampleRegistry = exampleRegistry;

        setLayout(new BorderLayout(0, 12));
        setBorder(new EmptyBorder(18, 22, 20, 22));
        setBackground(Color.WHITE);
        add(createHeader(), BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
        showWelcome();
    }

    public void showWelcome() {
        title.setText("Explore os padrões GoF");
        category.setText("Selecione um padrão no menu à esquerda");
        tabs.removeAll();
        tabs.addTab("Início", centeredMessage(
                "<html><div style='text-align:center'><h2>23 Design Patterns</h2>"
                + "<p>Escolha um item para consultar a teoria, conhecer as classes "
                + "da implementação e executar o exemplo interativo.</p></div></html>"));
    }

    public void showPattern(PatternDefinition pattern) {
        title.setText(pattern.getDisplayName());
        category.setText(pattern.getCategory().getDisplayName() + " — "
                + pattern.getCategory().getDescription());

        Optional<PatternExample> registeredExample = exampleRegistry.create(pattern.getId());
        tabs.removeAll();
        tabs.addTab("Explicação", documentationTab(pattern));
        tabs.addTab("Como foi implementado", implementationTab(pattern, registeredExample));
        tabs.addTab("Exemplo interativo", interactionTab(pattern, registeredExample));
        tabs.setSelectedIndex(0);
    }

    private JComponent createHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        title.setFont(title.getFont().deriveFont(Font.BOLD, 27f));
        title.setForeground(new Color(22, 50, 79));
        category.setFont(category.getFont().deriveFont(13f));
        category.setForeground(new Color(84, 110, 122));
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(category);
        return header;
    }

    private JComponent documentationTab(PatternDefinition pattern) {
        JEditorPane document = htmlPane();
        document.setText(documentationLoader.loadAsHtml(pattern.getDocumentationPath()));
        document.setCaretPosition(0);
        return borderlessScroll(document);
    }

    private JComponent implementationTab(PatternDefinition pattern,
            Optional<PatternExample> registeredExample) {
        String explanation = registeredExample
                .map(PatternExample::getImplementationExplanation)
                .orElse("O exemplo interativo deste padrão ainda não foi implementado. "
                        + "Quando ele for registrado, esta área explicará os participantes "
                        + "utilizados e o efeito de cada ação disponível na tela.");

        JEditorPane document = htmlPane();
        document.setText(documentationLoader.loadSectionAsHtml(pattern.getDocumentationPath(),
                "Implementação neste projeto", pattern.getImplementationPackage(), explanation));
        document.setCaretPosition(0);
        return borderlessScroll(document);
    }

    private JComponent interactionTab(PatternDefinition pattern,
            Optional<PatternExample> registeredExample) {
        if (registeredExample.isPresent()) {
            JComponent component = registeredExample.get().createComponent();
            component.setBorder(new EmptyBorder(16, 16, 16, 16));
            return component;
        }
        return centeredMessage("<html><div style='text-align:center'><h2>Exemplo em preparação</h2>"
                + "<p>A navegação para <b>" + DocumentationLoader.escape(pattern.getDisplayName())
                + "</b> está funcionando.</p><p>O painel interativo aparecerá aqui quando a "
                + "implementação for conectada ao registro de exemplos.</p></div></html>");
    }

    private JEditorPane htmlPane() {
        JEditorPane pane = new JEditorPane("text/html", "");
        pane.setEditable(false);
        pane.setBackground(Color.WHITE);
        pane.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);
        return pane;
    }

    private JScrollPane borderlessScroll(Component component) {
        JScrollPane scroll = new JScrollPane(component);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    private JComponent centeredMessage(String message) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        JLabel label = new JLabel(message, SwingConstants.CENTER);
        label.setBorder(new EmptyBorder(30, 30, 30, 30));
        label.setPreferredSize(new Dimension(480, 240));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
}
