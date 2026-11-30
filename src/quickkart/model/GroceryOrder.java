
package quickkart.model;

import java.util.ArrayList;
import java.util.List;

public class GroceryOrder implements Comparable<GroceryOrder> {

    private int id;
    private int customerId;
    private String status;
    private List<OrderItem> items = new ArrayList<OrderItem>();

    // Constructor to initialize order details
    public GroceryOrder(int id, int customerId, String status) {
        this.id = id;
        this.customerId = customerId;
        this.status = status;
    }

    // Getter for order ID
    public int getId() {
        return id;
    }

    // Getter for customer ID
    public int getCustomerId() {
        return customerId;
    }

    // Getter for order status
    public String getStatus() {
        return status;
    }

    // Setter to update order status
    public void setStatus(String status) {
        this.status = status;
    }

    // Getter for order items
    public List<OrderItem> getItems() {
        return items;
    }

    // Add an item to the order
    public void addItem(OrderItem item) {
        items.add(item);
    }

    // Calculate total order amount
    public double getTotal() {
        double total = 0;

        for (OrderItem item : items) {
            total += item.getQuantity() * item.getUnitPrice();
        }

        return total;
    }

    // Compare orders based on their IDs
    @Override
    public int compareTo(GroceryOrder other) {
        return Integer.compare(this.id, other.id);
    }
}
