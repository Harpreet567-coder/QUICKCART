package quickkart.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        UITheme.install();

        setTitle("QuickKart | Dark Store Control Centre");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1050, 680));
        setSize(1240, 790);
        setLocationRelativeTo(null);

        getContentPane().setBackground(UITheme.BG);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.PANEL);
        header.setBorder(new EmptyBorder(18, 24, 18, 24));

        // Brand section
        JPanel brand = new JPanel(new GridLayout(2, 1, 0, 4));
        brand.setOpaque(false);

        JLabel name = new JLabel("QUICKKART");
        name.setForeground(UITheme.ACCENT);
        name.setFont(new Font("SansSerif", Font.BOLD, 23));

        JLabel sub = UITheme.muted("DARK STORE  /  OPERATIONS CONTROL CENTRE");

        brand.add(name);
        brand.add(sub);

        // System status
        JLabel live = new JLabel("●  SYSTEM CONSOLE");
        live.setForeground(UITheme.ACCENT);
        live.setFont(new Font("SansSerif", Font.BOLD, 11));

        header.add(brand, BorderLayout.WEST);
        header.add(live, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // Tabs
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.setBorder(new EmptyBorder(12, 16, 12, 16));

        tabs.addTab("  Overview  ", new OverviewPanel());
        tabs.addTab("  Orders  ", new OrderPanel());
        tabs.addTab("  Inventory  ", new InventoryPanel());
        tabs.addTab("  Team  ", new StaffPanel());

        add(tabs, BorderLayout.CENTER);

        // Footer
        JLabel footer = UITheme.muted(
                "JAVA SWING  •  OOP  •  COLLECTIONS  •  THREADS  •  JDBC / MYSQL"
        );

        footer.setBorder(new EmptyBorder(8, 22, 12, 22));

        add(footer, BorderLayout.SOUTH);
    }
}