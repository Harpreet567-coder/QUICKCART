package quickkart.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import quickkart.dao.EmployeeDAO;
import quickkart.model.*;

public class StaffPanel extends JPanel {

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{
                    "EMPLOYEE ID",
                    "NAME",
                    "ROLE",
                    "PHONE",
                    "SALARY",
                    "RESPONSIBILITY"
            }, 0) {

        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    private final JTable table = new JTable(model);

    public StaffPanel() {

        setLayout(new BorderLayout(14, 14));
        setBackground(UITheme.BG);
        setBorder(new EmptyBorder(18, 20, 18, 20));

        // Heading section
        JPanel head = new JPanel(new BorderLayout(5, 5));
        head.setOpaque(false);

        head.add(UITheme.heading("Team directory"), BorderLayout.NORTH);
        head.add(
                UITheme.muted("Picker and delivery-partner workforce registered in the database."),
                BorderLayout.CENTER
        );

        add(head, BorderLayout.NORTH);

        // Main card
        JPanel card = UITheme.card();

        // Toolbar
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);

        JLabel tag = new JLabel("OPERATIONS TEAM");
        tag.setForeground(UITheme.ACCENT);
        tag.setFont(new Font("SansSerif", Font.BOLD, 11));

        JButton refresh = UITheme.button("Refresh team", false);

        bar.add(tag, BorderLayout.WEST);
        bar.add(refresh, BorderLayout.EAST);

        card.add(bar, BorderLayout.NORTH);

        // Employee table
        UITheme.styleTable(table);
        card.add(UITheme.scroll(table), BorderLayout.CENTER);

        add(card, BorderLayout.CENTER);

        // Refresh button
        refresh.addActionListener(e -> load());

        load();
    }

    // Loads picker and delivery partner details from database
    private void load() {

        model.setRowCount(0);

        try {

            EmployeeDAO dao = new EmployeeDAO();

            // Load all pickers
            for (Picker p : dao.findPickers()) {

                model.addRow(new Object[]{
                        p.getId(),
                        p.getName(),
                        "PICKER",
                        p.getPhone(),
                        String.format("₹ %.2f", p.getSalary()),
                        p.getWorkDescription()
                });
            }

            // Load all delivery partners
            for (DeliveryPartner p : dao.findPartners()) {

                model.addRow(new Object[]{
                        p.getId(),
                        p.getName(),
                        "DELIVERY",
                        p.getPhone(),
                        String.format("₹ %.2f", p.getSalary()),
                        p.getWorkDescription()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Team data unavailable.\n" + e.getMessage(),
                    "QuickKart",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}