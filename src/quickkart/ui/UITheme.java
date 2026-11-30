package quickkart.ui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;

/** Shared dark visual theme for the QuickKart Swing application. */
public final class UITheme {

    public static final Color BG = new Color(13, 18, 30);
    public static final Color PANEL = new Color(22, 30, 46);
    public static final Color PANEL_ALT = new Color(29, 39, 58);
    public static final Color INPUT = new Color(17, 25, 40);

    public static final Color TEXT = new Color(235, 241, 250);
    public static final Color MUTED = new Color(151, 165, 187);

    public static final Color ACCENT = new Color(48, 211, 160);
    public static final Color BLUE = new Color(83, 151, 255);
    public static final Color RED = new Color(245, 105, 116);

    public static final Color BORDER = new Color(48, 61, 83);

    // Private constructor prevents object creation
    private UITheme() {
    }

    // Applies the common theme to Swing components
    public static void install() {

        UIManager.put("Panel.background", BG);

        UIManager.put("OptionPane.background", PANEL);
        UIManager.put("OptionPane.messageForeground", TEXT);

        UIManager.put("Label.foreground", TEXT);

        UIManager.put("TabbedPane.background", BG);
        UIManager.put("TabbedPane.foreground", TEXT);
        UIManager.put("TabbedPane.selected", PANEL_ALT);

        UIManager.put("ScrollPane.background", PANEL);

        UIManager.put("Table.background", PANEL);
        UIManager.put("Table.foreground", TEXT);
        UIManager.put("Table.selectionBackground", new Color(40, 76, 91));
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("Table.gridColor", BORDER);

        UIManager.put("TableHeader.background", PANEL_ALT);
        UIManager.put("TableHeader.foreground", TEXT);

        UIManager.put("TextField.background", INPUT);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("TextField.caretForeground", ACCENT);

        UIManager.put("ComboBox.background", INPUT);
        UIManager.put("ComboBox.foreground", TEXT);
    }

    // Creates a large heading label
    public static JLabel heading(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("SansSerif", Font.BOLD, 22));
        label.setForeground(TEXT);

        return label;
    }

    // Creates a small muted text label
    public static JLabel muted(String text) {

        JLabel label = new JLabel(text);

        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));

        return label;
    }

    // Creates a styled button
    public static JButton button(String text, boolean primary) {

        JButton b = new JButton(text);

        b.setFont(new Font("SansSerif", Font.BOLD, 12));

        b.setForeground(primary ? new Color(8, 30, 28) : TEXT);
        b.setBackground(primary ? ACCENT : PANEL_ALT);

        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(9, 15, 9, 15));

        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return b;
    }

    // Applies styling to a JTable
    public static void styleTable(JTable table) {

        table.setRowHeight(32);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));

        table.setFillsViewportHeight(true);
        table.setShowVerticalLines(false);

        table.setGridColor(BORDER);

        table.setSelectionBackground(new Color(40, 76, 91));
        table.setSelectionForeground(Color.WHITE);

        JTableHeader h = table.getTableHeader();

        h.setFont(new Font("SansSerif", Font.BOLD, 12));
        h.setPreferredSize(new Dimension(0, 36));

        h.setBorder(new MatteBorder(0, 0, 1, 0, BORDER));
    }

    // Creates a styled scroll pane
    public static JScrollPane scroll(JComponent component) {

        JScrollPane pane = new JScrollPane(component);

        pane.setBorder(new LineBorder(BORDER, 1, true));
        pane.getViewport().setBackground(PANEL);

        return pane;
    }

    // Creates a common card panel
    public static JPanel card() {

        JPanel p = new JPanel(new BorderLayout(8, 8));

        p.setBackground(PANEL);

        p.setBorder(
                new CompoundBorder(
                        new LineBorder(BORDER, 1, true),
                        new EmptyBorder(16, 16, 16, 16)
                )
        );

        return p;
    }
}