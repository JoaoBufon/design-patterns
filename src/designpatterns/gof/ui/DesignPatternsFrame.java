package designpatterns.gof.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreePath;

import designpatterns.gof.ui.example.PatternExampleRegistry;

/** Main window containing the navigation menu and the selected pattern screen. */
public final class DesignPatternsFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final PatternDetailsPanel detailsPanel;

    public DesignPatternsFrame(PatternExampleRegistry exampleRegistry) {
        super("Design Patterns GoF");
        detailsPanel = new PatternDetailsPanel(new DocumentationLoader(), exampleRegistry);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        setSize(1120, 720);
        setLocationRelativeTo(null);
        setJMenuBar(createMenuBar());
        setContentPane(createContent());
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout());
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, createNavigation(), detailsPanel);
        split.setDividerLocation(270);
        split.setDividerSize(6);
        split.setContinuousLayout(true);
        split.setBorder(BorderFactory.createEmptyBorder());
        content.add(split, BorderLayout.CENTER);
        return content;
    }

    private JPanel createNavigation() {
        JPanel navigation = new JPanel(new BorderLayout(0, 10));
        navigation.setBackground(new Color(22, 50, 79));
        navigation.setBorder(new EmptyBorder(18, 12, 14, 12));

        JLabel heading = new JLabel("Padrões GoF");
        heading.setForeground(Color.WHITE);
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 21f));
        heading.setBorder(new EmptyBorder(0, 6, 5, 0));
        navigation.add(heading, BorderLayout.NORTH);

        JTree tree = createPatternTree();
        JScrollPane scroll = new JScrollPane(tree);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        navigation.add(scroll, BorderLayout.CENTER);
        return navigation;
    }

    private JTree createPatternTree() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Design Patterns");
        for (PatternCategory category : PatternCategory.values()) {
            DefaultMutableTreeNode categoryNode = new DefaultMutableTreeNode(category);
            PatternCatalog.getAll().stream()
                    .filter(pattern -> pattern.getCategory() == category)
                    .forEach(pattern -> categoryNode.add(new DefaultMutableTreeNode(pattern)));
            root.add(categoryNode);
        }

        JTree tree = new JTree(root);
        tree.setRootVisible(false);
        tree.setShowsRootHandles(true);
        tree.setRowHeight(25);
        tree.setBorder(new EmptyBorder(6, 4, 6, 4));

        DefaultTreeCellRenderer renderer = new DefaultTreeCellRenderer();
        renderer.setLeafIcon(null);
        renderer.setOpenIcon(null);
        renderer.setClosedIcon(null);
        tree.setCellRenderer(renderer);

        tree.addTreeSelectionListener(event -> {
            TreePath path = event.getPath();
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) path.getLastPathComponent();
            Object selected = node.getUserObject();
            if (selected instanceof PatternDefinition) {
                detailsPanel.showPattern((PatternDefinition) selected);
            }
        });

        for (int row = 0; row < tree.getRowCount(); row++) {
            tree.expandRow(row);
        }
        return tree;
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu file = new JMenu("Arquivo");
        JMenuItem exit = new JMenuItem("Sair");
        exit.addActionListener(event -> dispose());
        file.add(exit);

        JMenu help = new JMenu("Ajuda");
        JMenuItem about = new JMenuItem("Sobre");
        about.addActionListener(event -> JOptionPane.showMessageDialog(this,
                "Material interativo de estudos dos 23 padrões GoF.",
                "Design Patterns em Java", JOptionPane.INFORMATION_MESSAGE));
        help.add(about);

        menuBar.add(file);
        menuBar.add(help);
        return menuBar;
    }
}
