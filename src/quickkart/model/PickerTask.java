
package quickkart.model;

public class PickerTask {

    private int orderId;
    private int pickerId;

    // Constructor to initialize picker task details
    public PickerTask(int orderId, int pickerId) {
        this.orderId = orderId;
        this.pickerId = pickerId;
    }

    // Getter for order ID
    public int getOrderId() {
        return orderId;
    }

    // Getter for picker ID
    public int getPickerId() {
        return pickerId;
    }
}
