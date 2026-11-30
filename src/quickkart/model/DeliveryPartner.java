
package quickkart.model;

public class DeliveryPartner extends Employee {

    private boolean available = true;

    // Constructor to initialize delivery partner details
    public DeliveryPartner(int id, String name, String phone, double salary) {
        super(id, name, phone, salary);
    }

    // Check delivery partner availability
    public boolean isAvailable() {
        return available;
    }

    // Update delivery partner availability
    public void setAvailable(boolean value) {
        available = value;
    }

    // Override work description method
    @Override
    public String getWorkDescription() {
        return "Delivers packed orders";
    }

    // Override role method
    @Override
    public String getRole() {
        return "Delivery Partner";
    }
}
