
package quickkart.model;

public class DeliveryTask {

    private int orderId;
    private int partnerId;

    // Constructor to initialize delivery task details
    public DeliveryTask(int orderId, int partnerId) {
        this.orderId = orderId;
        this.partnerId = partnerId;
    }

    // Getter for order ID
    public int getOrderId() {
        return orderId;
    }

    // Getter for delivery partner ID
    public int getPartnerId() {
        return partnerId;
    }
}
