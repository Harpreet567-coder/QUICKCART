
package quickkart.model;

public class Product {

    private int id;
    private String name;
    private String category;
    private double price;

    // Constructor to initialize product details
    public Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Getter for product ID
    public int getId() {
        return id;
    }

    // Getter for product name
    public String getName() {
        return name;
    }

    // Getter for product category
    public String getCategory() {
        return category;
    }

    // Getter for product price
    public double getPrice() {
        return price;
    }

    // Convert product details into a readable string
    @Override
    public String toString() {
        return name + " (Rs. " + price + ")";
    }
}
