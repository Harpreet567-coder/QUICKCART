
package quickkart.model;

public class Picker extends Employee {

    private boolean available = true;

    // Constructor to initialize picker details
    public Picker(int id, String name, String phone, double salary) {
        super(id, name, phone, salary);
    }

    // Check picker availability
    public boolean isAvailable() {
        return available;
    }

    // Update picker availability
    public void setAvailable(boolean value) {
        available = value;
    }

    // Override work description method
    @Override
    public String getWorkDescription() {
        return "Picks and packs grocery orders";
    }

    // Override role method
    @Override
    public String getRole() {
        return "Picker";
    }
}
