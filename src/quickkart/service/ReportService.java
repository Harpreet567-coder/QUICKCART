package quickkart.service;

import quickkart.dao.*;

import java.sql.SQLException;

public class ReportService implements Printable {

    @Override
    public String createReport() {

        try {
            return "QUICKKART SUMMARY\n"
                    + "Products: " + new ProductDAO().findAll().size() + "\n"
                    + "Orders: " + new OrderDAO().findAll().size() + "\n"
                    + "Inventory bins: " + new InventoryDAO().findAll().size();

        } catch (SQLException e) {
            return "Database report unavailable: " + e.getMessage();
        }
    }
}