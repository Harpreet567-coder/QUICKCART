
package quickkart.model;

public class OrderItem {

    private int productId;
    private int quantity;
    private double unitPrice;

    // Constructor to initialize order item details
    public OrderItem(int productId, int quantity, double unitPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    // Getter for product ID
    public int getProductId() {
        return productId;
    }

    // Getter for quantity
    public int getQuantity() {
        return quantity;
    }

    // Getter for unit price
    public double getUnitPrice() {
        return unitPrice;
    }
}
