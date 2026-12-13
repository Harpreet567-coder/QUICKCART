package quickkart.service;

import quickkart.dao.OrderDAO;
import quickkart.exception.OrderException;
import quickkart.model.GroceryOrder;

import java.sql.SQLException;
import java.util.List;

public class OrderService implements Searchable<GroceryOrder>, Printable {

    private OrderDAO dao = new OrderDAO();

    public int placeOrder(int customerId, int productId, int quantity) throws OrderException {

        if (customerId <= 0) {
            throw new OrderException("Customer ID must be positive.");
        }

        if (productId <= 0 || quantity <= 0) {
            throw new OrderException("Select a product and enter a positive quantity.");
        }

        try {
            return dao.createOrder(customerId, productId, quantity);
        } catch (SQLException e) {
            throw new OrderException("Could not place order: " + e.getMessage());
        }
    }

    /** Kept for compatibility with earlier project code. */
    public int placeOrder(int customerId) throws OrderException {
        throw new OrderException("Choose a product and quantity before placing an order.");
    }

    public List<GroceryOrder> allOrders() throws SQLException {
        return dao.findAll();
    }

    public void changeStatus(int id, String status) throws OrderException {

        try {
            dao.updateStatus(id, status);
        } catch (SQLException e) {
            throw new OrderException(e.getMessage());
        }
    }

    /** Atomic status change: succeeds only if the order is still in the 'from' status. */
    public boolean advanceStatus(int id, String from, String to) throws OrderException {

        try {
            return dao.updateStatusIfCurrent(id, from, to);
        } catch (SQLException e) {
            throw new OrderException(e.getMessage());
        }
    }

    @Override
    public GroceryOrder searchById(int id) {

        try {
            for (GroceryOrder order : dao.findAll()) {
                if (order.getId() == id) {
                    return order;
                }
            }
        } catch (SQLException e) {
            return null;
        }

        return null;
    }

    @Override
    public String createReport() {

        try {
            StringBuilder b = new StringBuilder("ORDER REPORT\n");

            for (GroceryOrder o : allOrders()) {
                b.append(o.getId())
                 .append(" | ")
                 .append(o.getStatus())
                 .append("\n");
            }

            return b.toString();

        } catch (SQLException e) {
            return "Unable to create report: " + e.getMessage();
        }
    }
}