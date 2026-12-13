
package quickkart.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.List;

import quickkart.dao.ProductDAO;
import quickkart.dao.OrderDAO;
import quickkart.service.OrderService;
import quickkart.service.OrderWorkflowService;
import quickkart.service.ReportService;
import quickkart.util.CsvExporter;
import quickkart.model.GroceryOrder;
import quickkart.model.Product;

public class OrderPanel extends JPanel {

    private final OrderService service = new OrderService();
    private final OrderWorkflowService workflow = new OrderWorkflowService(3);
    private final JLabel workflowLog = UITheme.muted("Workflow: idle");

    private final JComboBox<Product> productBox =
            new JComboBox<Product>();

    private final JTextField customerId = new JTextField(7);
    private final JTextField quantity = new JTextField("1", 4);
    private final JTextField statusOrderId = new JTextField(6);

    private final JComboBox<String> statusBox =
            new JComboBox<String>(new String[]{
                "PLACED",
                "PROCESSING",
                "PICKING",
                "PACKED",
                "OUT_FOR_DELIVERY",
                "DELIVERED",
                "CANCELLED"
            });

    private final DefaultTableModel model =
            new DefaultTableModel(
                new Object[]{"ORDER ID", "CUSTOMER", "STATUS"}, 0
            ) {
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            };

    private final JTable table = new JTable(model);

    public OrderPanel() {

        setLayout(new BorderLayout(14, 14));
        setBackground(UITheme.BG);
        setBorder(new EmptyBorder(18, 20, 18, 20));

        // Heading
        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setOpaque(false);

        top.add(UITheme.heading("Order management"), BorderLayout.NORTH);

        top.add(
            UITheme.muted(
                "Create a customer order, reserve stock and manage its fulfilment status."
            ),
            BorderLayout.CENTER
        );

        add(top, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(12, 12));
        content.setOpaque(false);

        // Create order section
        JPanel create = UITheme.card();

        create.add(sectionLabel("CREATE NEW ORDER"), BorderLayout.NORTH);

        JPanel fields =
                new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        fields.setOpaque(false);

        fields.add(field("Customer ID", customerId));
        fields.add(field("Product", productBox));
        fields.add(field("Qty", quantity));

        JButton place = UITheme.button("＋  Place order", true);
        fields.add(place);

        create.add(fields, BorderLayout.CENTER);

        content.add(create, BorderLayout.NORTH);

        // Recent orders section
        JPanel list = UITheme.card();

        JPanel listHead = new JPanel(new BorderLayout());
        listHead.setOpaque(false);

        listHead.add(
            sectionLabel("RECENT ORDERS"),
            BorderLayout.WEST
        );

        JButton refresh = UITheme.button("Refresh", false);

        JButton reportButton = UITheme.button("Report", false);
        JButton exportButton = UITheme.button("Export CSV", false);

        JPanel headButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        headButtons.setOpaque(false);
        headButtons.add(reportButton);
        headButtons.add(exportButton);
        headButtons.add(refresh);

        listHead.add(workflowLog, BorderLayout.CENTER);
        listHead.add(headButtons, BorderLayout.EAST);

        list.add(listHead, BorderLayout.NORTH);

        UITheme.styleTable(table);
        list.add(UITheme.scroll(table), BorderLayout.CENTER);

        // Update and cancel section
        JPanel update =
                new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 4));

        update.setOpaque(false);

        update.add(UITheme.muted("Order #"));
        update.add(statusOrderId);
        update.add(statusBox);

        JButton updateButton =
                UITheme.button("Update status", false);

        JButton cancelButton =
                UITheme.button("Cancel Order", false);

        update.add(updateButton);
        update.add(cancelButton);

        JButton autoButton = UITheme.button("Auto-process", false);
        update.add(autoButton);

        list.add(update, BorderLayout.SOUTH);

        content.add(list, BorderLayout.CENTER);

        add(content, BorderLayout.CENTER);

        // Button actions
        place.addActionListener(e -> placeOrder());

        refresh.addActionListener(e -> loadOrders());

        updateButton.addActionListener(e -> updateStatus());

        cancelButton.addActionListener(e -> cancelOrder());

        autoButton.addActionListener(e -> autoProcess());

        reportButton.addActionListener(e -> showReport());

        exportButton.addActionListener(e -> exportCsv());

        loadProducts();
        loadOrders();
    }

    private JLabel sectionLabel(String text) {

        JLabel l = new JLabel(text);

        l.setForeground(UITheme.ACCENT);
        l.setFont(new Font("SansSerif", Font.BOLD, 11));

        return l;
    }

    private JPanel field(String label, JComponent input) {

        JPanel p = new JPanel(new BorderLayout(3, 4));
        p.setOpaque(false);

        JLabel l = UITheme.muted(label);

        p.add(l, BorderLayout.NORTH);
        p.add(input, BorderLayout.CENTER);

        return p;
    }

    private void loadProducts() {

        try {

            productBox.removeAllItems();

            for (Product p : new ProductDAO().findAll()) {
                productBox.addItem(p);
            }

        } catch (Exception e) {

            showError(
                "Products could not be loaded. Check the database connection.\n"
                + e.getMessage()
            );
        }
    }

    private void placeOrder() {

        try {

            int customer =
                    Integer.parseInt(customerId.getText().trim());

            int qty =
                    Integer.parseInt(quantity.getText().trim());

            Product product =
                    (Product) productBox.getSelectedItem();

            if (product == null) {
                throw new IllegalArgumentException(
                    "No product is available. Add products and inventory first."
                );
            }

            int id = service.placeOrder(
                    customer,
                    product.getId(),
                    qty
            );

            JOptionPane.showMessageDialog(
                this,
                "Order QK-" + id + " created. Inventory was updated.",
                "Order placed",
                JOptionPane.INFORMATION_MESSAGE
            );

            quantity.setText("1");
            loadOrders();

        } catch (NumberFormatException ex) {

            showError("Customer ID and quantity must be whole numbers.");

        } catch (Exception ex) {

            showError(ex.getMessage());
        }
    }

    private void updateStatus() {

        try {

            int id =
                    Integer.parseInt(statusOrderId.getText().trim());

            service.changeStatus(
                    id,
                    (String) statusBox.getSelectedItem()
            );

            loadOrders();

            JOptionPane.showMessageDialog(
                this,
                "Order status updated.",
                "Updated",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException ex) {

            showError("Enter a valid order ID.");

        } catch (Exception ex) {

            showError(ex.getMessage());
        }
    }

    // Cancel order method
    private void cancelOrder() {

        try {

            int id =
                    Integer.parseInt(statusOrderId.getText().trim());

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel order QK-" + id + "?\n"
                + "The reserved stock will be restored.",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {

                new OrderDAO().cancelOrder(id);

                loadOrders();

                JOptionPane.showMessageDialog(
                    this,
                    "Order QK-" + id + " cancelled successfully.\n"
                    + "Inventory quantity restored.",
                    "Order Cancelled",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            showError("Enter a valid order ID.");

        } catch (Exception ex) {

            showError(ex.getMessage());
        }
    }

    // Runs the selected order through picker -> packing -> delivery on a background thread
    private void autoProcess() {

        try {

            int id = Integer.parseInt(statusOrderId.getText().trim());

            workflow.submit(id, msg -> SwingUtilities.invokeLater(() -> {
                workflowLog.setText("Workflow: " + msg);
                loadOrders();
            }));

            workflowLog.setText("Workflow: order QK-" + id + " submitted...");

        } catch (NumberFormatException ex) {

            showError("Enter a valid order ID.");

        } catch (Exception ex) {

            showError(ex.getMessage());
        }
    }

    // Summary report built with Java streams
    private void showReport() {

        JTextArea area = new JTextArea(new ReportService().createReport());
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JOptionPane.showMessageDialog(
            this,
            new JScrollPane(area),
            "QuickKart Report",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Exports all orders to a CSV file
    private void exportCsv() {

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("orders.csv"));

        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {

            CsvExporter.exportOrders(
                service.allOrders(),
                chooser.getSelectedFile()
            );

            JOptionPane.showMessageDialog(
                this,
                "Orders exported to:\n" + chooser.getSelectedFile().getAbsolutePath(),
                "Export complete",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {

            showError("Export failed: " + ex.getMessage());
        }
    }

    private void loadOrders() {

        model.setRowCount(0);

        try {

            List<GroceryOrder> orders = service.allOrders();

            for (GroceryOrder o : orders) {

                model.addRow(
                    new Object[]{
                        "QK-" + o.getId(),
                        o.getCustomerId(),
                        o.getStatus()
                    }
                );
            }

        } catch (Exception e) {

            showError(
                "Orders could not be loaded.\n" + e.getMessage()
            );
        }
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "QuickKart",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
