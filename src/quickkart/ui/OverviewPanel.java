package quickkart.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;

import quickkart.db.DatabaseConnection;

public class OverviewPanel extends JPanel {

    private final JLabel productsValue = valueLabel();
    private final JLabel ordersValue = valueLabel();
    private final JLabel binsValue = valueLabel();
    private final JLabel lowValue = valueLabel();

    private final JTextArea activity = new JTextArea();

    public OverviewPanel() {

        setLayout(new BorderLayout(16, 16));
        setBackground(UITheme.BG);
        setBorder(new EmptyBorder(20, 22, 20, 22));

        // Heading section
        JPanel heading = new JPanel(new BorderLayout(4, 4));
        heading.setOpaque(false);

        heading.add(UITheme.heading("Operations overview"), BorderLayout.NORTH);
        heading.add(
                UITheme.muted("A live snapshot of your dark-store operations."),
                BorderLayout.CENTER
        );

        JButton refresh = UITheme.button("↻  Refresh data", true);
        heading.add(refresh, BorderLayout.EAST);

        add(heading, BorderLayout.NORTH);

        // Main body
        JPanel body = new JPanel(new BorderLayout(14, 14));
        body.setOpaque(false);

        // Metric cards
        JPanel cards = new JPanel(new GridLayout(1, 4, 12, 12));
        cards.setOpaque(false);

        cards.add(metric("PRODUCTS", productsValue, "Catalog items"));
        cards.add(metric("TOTAL ORDERS", ordersValue, "Orders recorded"));
        cards.add(metric("INVENTORY BINS", binsValue, "Mapped locations"));
        cards.add(metric("LOW STOCK", lowValue, "5 units or less"));

        body.add(cards, BorderLayout.NORTH);

        // Latest order activity section
        JPanel note = UITheme.card();

        JLabel label = new JLabel("LATEST ORDER ACTIVITY");
        label.setForeground(UITheme.ACCENT);
        label.setFont(new Font("SansSerif", Font.BOLD, 11));

        note.add(label, BorderLayout.NORTH);

        activity.setEditable(false);
        activity.setFont(new Font("Monospaced", Font.PLAIN, 13));
        activity.setForeground(UITheme.TEXT);
        activity.setBackground(UITheme.PANEL);
        activity.setBorder(new EmptyBorder(8, 2, 8, 2));

        note.add(UITheme.scroll(activity), BorderLayout.CENTER);

        body.add(note, BorderLayout.CENTER);

        add(body, BorderLayout.CENTER);

        // Refresh button loads updated database information
        refresh.addActionListener(e -> load());

        load();
    }

    // Creates a label to display metric values
    private JLabel valueLabel() {

        JLabel l = new JLabel("—");
        l.setForeground(UITheme.TEXT);
        l.setFont(new Font("SansSerif", Font.BOLD, 29));

        return l;
    }

    // Creates a metric card
    private JPanel metric(String title, JLabel value, String caption) {

        JPanel p = UITheme.card();

        JLabel t = new JLabel(title);
        t.setForeground(UITheme.MUTED);
        t.setFont(new Font("SansSerif", Font.BOLD, 10));

        p.add(t, BorderLayout.NORTH);
        p.add(value, BorderLayout.CENTER);
        p.add(UITheme.muted(caption), BorderLayout.SOUTH);

        return p;
    }

    // Fetches dashboard information from the MySQL database
    private void load() {

        String[] queries = {
                "SELECT COUNT(*) FROM products",
                "SELECT COUNT(*) FROM grocery_orders",
                "SELECT COUNT(*) FROM inventory_bins",
                "SELECT COUNT(*) FROM inventory_bins WHERE quantity<=5"
        };

        JLabel[] labels = {
                productsValue,
                ordersValue,
                binsValue,
                lowValue
        };

        try (Connection c = DatabaseConnection.getConnection()) {

            // Fetches the count for each metric
            for (int i = 0; i < queries.length; i++) {

                try (Statement s = c.createStatement();
                     ResultSet r = s.executeQuery(queries[i])) {

                    if (r.next()) {
                        labels[i].setText(String.valueOf(r.getInt(1)));
                    }
                }
            }

            // Fetches the latest 8 orders
            StringBuilder b = new StringBuilder();

            try (Statement s = c.createStatement();
                 ResultSet r = s.executeQuery(
                         "SELECT order_id,customer_id,status,created_at "
                                 + "FROM grocery_orders "
                                 + "ORDER BY order_id DESC LIMIT 8"
                 )) {

                while (r.next()) {

                    b.append(String.format(
                            "QK-%-6d  Customer %-4d  %-18s  %s%n",
                            r.getInt(1),
                            r.getInt(2),
                            r.getString(3),
                            r.getTimestamp(4)
                    ));
                }
            }

            activity.setText(
                    b.length() == 0
                            ? "No orders have been placed yet."
                            : b.toString()
            );

        } catch (Exception e) {

            activity.setText(
                    "Database connection unavailable.\n"
                            + "Run database/quickkart.sql and configure "
                            + "your MySQL credentials in DatabaseConnection.java.\n\n"
                            + e.getMessage()
            );

            for (JLabel l : labels) {
                l.setText("—");
            }
        }
    }
}