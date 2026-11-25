package quickkart.dao;
import quickkart.db.DatabaseConnection;
import quickkart.model.InventoryBin;
import java.sql.*;
import java.util.*;
public class InventoryDAO {
    public List<InventoryBin> findAll() throws SQLException {
        List<InventoryBin> list = new ArrayList<InventoryBin>();
        String sql = "SELECT aisle_no,bin_no,product_id,quantity FROM inventory_bins ORDER BY aisle_no,bin_no";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while (r.next()) list.add(new InventoryBin(r.getInt(1), r.getInt(2), r.getInt(3), r.getInt(4)));
        }
        return list;
    }
    public synchronized void updateQuantity(int aisle, int bin, int quantity) throws SQLException {
        if (quantity < 0) throw new SQLException("Quantity cannot be negative.");
        String sql = "UPDATE inventory_bins SET quantity=? WHERE aisle_no=? AND bin_no=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, quantity); p.setInt(2, aisle); p.setInt(3, bin);
            if (p.executeUpdate() == 0) throw new SQLException("No inventory bin exists for aisle " + aisle + ", bin " + bin + ".");
        }
    }
}
//read and update stock