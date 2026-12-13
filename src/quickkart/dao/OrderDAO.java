
package quickkart.dao;

import quickkart.db.DatabaseConnection;
import quickkart.model.GroceryOrder;
import java.sql.*;
import java.util.*;

public class OrderDAO {

    // Display all orders
    public List<GroceryOrder> findAll() throws SQLException {
        List<GroceryOrder> list = new ArrayList<GroceryOrder>();

        String sql = "SELECT order_id, customer_id, status "
                   + "FROM grocery_orders ORDER BY order_id DESC";

        try (
            Connection c = DatabaseConnection.getConnection();
            PreparedStatement p = c.prepareStatement(sql);
            ResultSet r = p.executeQuery()
        ) {
            while (r.next()) {
                list.add(
                    new GroceryOrder(
                        r.getInt(1),
                        r.getInt(2),
                        r.getString(3)
                    )
                );
            }
        }

        return list;
    }

    // Create order and deduct stock
    public int createOrder(int customerId, int productId, int quantity)
            throws SQLException {

        String stockSql =
            "SELECT ib.aisle_no, ib.bin_no, ib.quantity, p.price "
            + "FROM inventory_bins ib JOIN products p "
            + "ON p.product_id = ib.product_id "
            + "WHERE ib.product_id = ? FOR UPDATE";

        String orderSql =
            "INSERT INTO grocery_orders(customer_id, status) "
            + "VALUES(?,'PLACED')";

        String itemSql =
            "INSERT INTO order_items(order_id, product_id, quantity, unit_price) "
            + "VALUES(?,?,?,?)";

        String updateSql =
            "UPDATE inventory_bins SET quantity = quantity - ? "
            + "WHERE aisle_no = ? AND bin_no = ? AND quantity >= ?";

        try (Connection c = DatabaseConnection.getConnection()) {

            c.setAutoCommit(false);

            try {
                int aisle, bin, available;
                double price;

                try (PreparedStatement p = c.prepareStatement(stockSql)) {
                    p.setInt(1, productId);

                    try (ResultSet r = p.executeQuery()) {
                        if (!r.next()) {
                            throw new SQLException(
                                "No inventory bin is configured for this product."
                            );
                        }

                        aisle = r.getInt(1);
                        bin = r.getInt(2);
                        available = r.getInt(3);
                        price = r.getDouble(4);
                    }
                }

                if (quantity <= 0) {
                    throw new SQLException(
                        "Quantity must be greater than zero."
                    );
                }

                if (available < quantity) {
                    throw new SQLException(
                        "Insufficient stock. Available quantity: " + available
                    );
                }

                int orderId;

                try (PreparedStatement p = c.prepareStatement(
                        orderSql, Statement.RETURN_GENERATED_KEYS)) {

                    p.setInt(1, customerId);
                    p.executeUpdate();

                    try (ResultSet keys = p.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException(
                                "Order ID could not be generated."
                            );
                        }

                        orderId = keys.getInt(1);
                    }
                }

                try (PreparedStatement p = c.prepareStatement(itemSql)) {
                    p.setInt(1, orderId);
                    p.setInt(2, productId);
                    p.setInt(3, quantity);
                    p.setDouble(4, price);

                    p.executeUpdate();
                }

                try (PreparedStatement p = c.prepareStatement(updateSql)) {
                    p.setInt(1, quantity);
                    p.setInt(2, aisle);
                    p.setInt(3, bin);
                    p.setInt(4, quantity);

                    if (p.executeUpdate() != 1) {
                        throw new SQLException(
                            "Stock changed while placing the order. Please retry."
                        );
                    }
                }

                c.commit();
                return orderId;

            } catch (SQLException ex) {
                c.rollback();
                throw ex;

            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    // Update order status
    public void updateStatus(int orderId, String status)
            throws SQLException {

        try (
            Connection c = DatabaseConnection.getConnection();
            PreparedStatement p = c.prepareStatement(
                "UPDATE grocery_orders SET status = ? WHERE order_id = ?"
            )
        ) {
            p.setString(1, status);
            p.setInt(2, orderId);

            if (p.executeUpdate() == 0) {
                throw new SQLException("Order not found: " + orderId);
            }
        }
    }

    // Atomic compare-and-set: change status only if it is still `from`
    public boolean updateStatusIfCurrent(int orderId, String from, String to)
            throws SQLException {

        try (
            Connection c = DatabaseConnection.getConnection();
            PreparedStatement p = c.prepareStatement(
                "UPDATE grocery_orders SET status = ? WHERE order_id = ? AND status = ?"
            )
        ) {
            p.setString(1, to);
            p.setInt(2, orderId);
            p.setString(3, from);

            return p.executeUpdate() == 1;
        }
    }

    // Cancel order and restore stock
    public void cancelOrder(int orderId) throws SQLException {

        String checkSql =
            "SELECT status FROM grocery_orders WHERE order_id = ? FOR UPDATE";

        String itemSql =
            "SELECT product_id, quantity FROM order_items WHERE order_id = ?";

        String stockSql =
            "UPDATE inventory_bins SET quantity = quantity + ? "
            + "WHERE product_id = ?";

        String cancelSql =
            "UPDATE grocery_orders SET status = 'CANCELLED' WHERE order_id = ?";

        try (Connection c = DatabaseConnection.getConnection()) {

            c.setAutoCommit(false);

            try {

                // Check whether order exists and is placed
                try (PreparedStatement p = c.prepareStatement(checkSql)) {
                    p.setInt(1, orderId);

                    try (ResultSet r = p.executeQuery()) {
                        if (!r.next()) {
                            throw new SQLException("Order not found.");
                        }

                        if (!"PLACED".equalsIgnoreCase(r.getString("status"))) {
                            throw new SQLException(
                                "Only PLACED orders can be cancelled."
                            );
                        }
                    }
                }

                // Restore inventory quantity
                try (PreparedStatement p = c.prepareStatement(itemSql)) {
                    p.setInt(1, orderId);

                    try (ResultSet r = p.executeQuery()) {
                        boolean found = false;

                        while (r.next()) {
                            found = true;

                            try (PreparedStatement stock =
                                    c.prepareStatement(stockSql)) {

                                stock.setInt(1, r.getInt("quantity"));
                                stock.setInt(2, r.getInt("product_id"));

                                if (stock.executeUpdate() == 0) {
                                    throw new SQLException(
                                        "Inventory record not found."
                                    );
                                }
                            }
                        }

                        if (!found) {
                            throw new SQLException("No order items found.");
                        }
                    }
                }

                // Change order status to CANCELLED
                try (PreparedStatement p = c.prepareStatement(cancelSql)) {
                    p.setInt(1, orderId);
                    p.executeUpdate();
                }

                c.commit();

            } catch (SQLException ex) {
                c.rollback();
                throw ex;

            } finally {
                c.setAutoCommit(true);
            }
        }
    }
}
