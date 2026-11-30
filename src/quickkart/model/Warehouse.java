
package quickkart.model;

public class Warehouse {

    private String name;
    private int aisleCount;
    private int binCount;

    // Constructor to initialize warehouse details
    public Warehouse(String name, int aisleCount, int binCount) {
        this.name = name;
        this.aisleCount = aisleCount;
        this.binCount = binCount;
    }

    // Getter for warehouse name
    public String getName() {
        return name;
    }

    // Getter for total number of aisles
    public int getAisleCount() {
        return aisleCount;
    }

    // Getter for total number of bins
    public int getBinCount() {
        return binCount;
    }
}
