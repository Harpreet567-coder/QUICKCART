
package quickkart.model;

// This class represents one inventory bin in the warehouse
public class InventoryBin {

    // Private variables to store bin information
    private int aisle;
    private int bin;
    private int productId;
    private int quantity;

    // Constructor: initializes all four variables
    // when an InventoryBin object is created
    public InventoryBin(int aisle, int bin, int productId, int quantity) {

        // 'this' refers to the current object's variables
        this.aisle = aisle;
        this.bin = bin;
        this.productId = productId;
        this.quantity = quantity;
    }

    // Getter method: returns the aisle number
    public int getAisle() {
        return aisle;
    }

    // Getter method: returns the bin number
    public int getBin() {
        return bin;
    }

    // Getter method: returns the product ID
    public int getProductId() {
        return productId;
    }

    // Getter method: returns the product quantity
    public int getQuantity() {
        return quantity;
    }

    // Setter method: changes the product quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
