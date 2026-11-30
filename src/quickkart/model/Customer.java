
package quickkart.model;

public class Customer extends User {

    private String address;

    // Constructor to initialize customer details
    public Customer(int id, String name, String phone, String address) {
        super(id, name, phone);
        this.address = address;
    }

    // Getter for customer address
    public String getAddress() {
        return address;
    }

    // Setter for customer address
    public void setAddress(String address) {
        this.address = address;
    }

    // Override the getRole() method of User class
    @Override
    public String getRole() {
        return "Customer";
    }
}
