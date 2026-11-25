package quickkart.service;
import quickkart.dao.*;
import java.sql.SQLException;
public class ReportService implements Printable {
    @Override public String createReport() {
        try { return "QUICKKART SUMMARY\nProducts: "+new ProductDAO().findAll().size()+"\nOrders: "+new OrderDAO().findAll().size()+"\nInventory bins: "+new InventoryDAO().findAll().size(); }
        catch(SQLException e){ return "Database report unavailable: "+e.getMessage(); }
    }
}
