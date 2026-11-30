
package quickkart.model;

public class Aisle {

    private int aisleNumber;
    private String category;

    // Constructor to initialize aisle details
    public Aisle(int aisleNumber, String category) {
        this.aisleNumber = aisleNumber;
        this.category = category;
    }

    // Getter for aisle number
    public int getAisleNumber() {
        return aisleNumber;
    }

    // Getter for aisle category
    public String getCategory() {
        return category;
    }
}
