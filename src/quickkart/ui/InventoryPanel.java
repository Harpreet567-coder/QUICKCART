
package quickkart.ui;
//h
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import quickkart.dao.InventoryDAO;
import quickkart.dao.ProductDAO;
import quickkart.model.InventoryBin;
import quickkart.model.Product;

public class InventoryPanel extends JPanel {

    private final DefaultTableModel model =
        new DefaultTableModel(
            new Object[]{
                "AISLE", "BIN", "PRODUCT ID",
                "PRODUCT", "QUANTITY", "STOCK LEVEL"
            }, 0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

    private final JTable table = new JTable(model);

    private final JTextField aisle = new JTextField(4);
    private final JTextField bin = new JTextField(4);
    private final JTextField quantity = new JTextField(5);

    private final JComboBox<String> actionBox =
        new JComboBox<String>(
            new String[]{"INCREASE", "DECREASE"}
        );

    public InventoryPanel() {

        setLayout(new BorderLayout(14, 14));
        setBackground(UITheme.BG);
        setBorder(new EmptyBorder(18, 20, 18, 20));

        // Heading
        JPanel head = new JPanel(new BorderLayout(5, 5));
        head.setOpaque(false);

        head.add(
            UITheme.heading("Inventory control"),
            BorderLayout.NORTH
        );

        head.add(
            UITheme.muted(
                "Monitor bin-level stock and increase or decrease quantities."
            ),
            BorderLayout.CENTER
        );

        add(head, BorderLayout.NORTH);

        // Main inventory card
        JPanel main = UITheme.card();

        JPanel title = new JPanel(new BorderLayout());
        title.setOpaque(false);

        JLabel label =
            new JLabel("AISLE / BIN STOCK REGISTER");

        label.setForeground(UITheme.ACCENT);
        label.setFont(new Font("SansSerif", Font.BOLD, 11));

        JButton refresh = UITheme.button("Refresh", false);

        title.add(label, BorderLayout.WEST);
        title.add(refresh, BorderLayout.EAST);

        main.add(title, BorderLayout.NORTH);

        UITheme.styleTable(table);
        main.add(UITheme.scroll(table), BorderLayout.CENTER);

        // Stock update section
        JPanel edit =
            new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));

        edit.setOpaque(false);

        edit.add(field("Aisle", aisle));
        edit.add(field("Bin", bin));
        edit.add(field("Action", actionBox));
        edit.add(field("Quantity", quantity));

        JButton update =
            UITheme.button("Update stock", true);

        edit.add(update);

        main.add(edit, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        refresh.addActionListener(e -> load());

        update.addActionListener(e -> updateStock());

        load();
    }

    private JPanel field(String name, JComponent c) {

        JPanel p = new JPanel(new BorderLayout(3, 3));
        p.setOpaque(false);

        p.add(UITheme.muted(name), BorderLayout.NORTH);
        p.add(c, BorderLayout.CENTER);

        return p;
    }

    // Load inventory records
    private void load() {

        model.setRowCount(0);

        try {

            List<InventoryBin> bins =
                new InventoryDAO().findAll();

            List<Product> products =
                new ProductDAO().findAll();

            for (InventoryBin b : bins) {

                String name = "Product #" + b.getProductId();

                for (Product p : products) {
                    if (p.getId() == b.getProductId()) {
                        name = p.getName();
                        break;
                    }
                }

                model.addRow(
                    new Object[]{
                        b.getAisle(),
                        b.getBin(),
                        b.getProductId(),
                        name,
                        b.getQuantity(),
                        b.getQuantity() <= 5
                            ? "LOW STOCK"
                            : "IN STOCK"
                    }
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Inventory unavailable. Check MySQL.\n"
                    + e.getMessage(),
                "QuickKart",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Increase or decrease stock
    private void updateStock() {

        try {

            int a = Integer.parseInt(
                aisle.getText().trim()
            );

            int b = Integer.parseInt(
                bin.getText().trim()
            );

            int q = Integer.parseInt(
                quantity.getText().trim()
            );

            if (a <= 0 || b <= 0 || q <= 0) {
                throw new NumberFormatException();
            }

            InventoryDAO dao = new InventoryDAO();

            // Find current quantity
            int currentQuantity = -1;

            for (InventoryBin item : dao.findAll()) {

                if (item.getAisle() == a &&
                    item.getBin() == b) {

                    currentQuantity = item.getQuantity();
                    break;
                }
            }

            if (currentQuantity == -1) {
                throw new Exception("Inventory bin not found.");
            }

            int newQuantity;

            // Increase stock
            if ("INCREASE".equals(actionBox.getSelectedItem())) {

                newQuantity = Math.addExact(currentQuantity, q);

            }

            // Decrease stock
            else {

                if (q > currentQuantity) {

                    throw new Exception(
                        "Insufficient stock! Current quantity: "
                        + currentQuantity
                    );
                }

                newQuantity = currentQuantity - q;
            }

            // Update database
            dao.updateQuantity(a, b, newQuantity);

            load();

            JOptionPane.showMessageDialog(
                this,
                "Stock updated successfully!\n"
                + "Previous quantity: " + currentQuantity
                + "\nNew quantity: " + newQuantity,
                "Inventory Updated",
                JOptionPane.INFORMATION_MESSAGE
            );

            quantity.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Aisle, bin and quantity must be valid positive numbers.",
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (ArithmeticException e) {

            JOptionPane.showMessageDialog(
                this,
                "Stock quantity is too large.",
                "Invalid Quantity",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception e) {
 
            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Inventory Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
