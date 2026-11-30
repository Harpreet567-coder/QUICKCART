
package quickkart.model;

public class User {

    private int id;
    private String name;
    private String phone;

    // Constructor to initialize user details
    public User(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // Getter for user ID
    public int getId() {
        return id;
    }

    // Getter for user name
    public String getName() {
        return name;
    }

    // Getter for user phone number
    public String getPhone() {
        return phone;
    }

    // Setter to update user name
    public void setName(String name) {
        this.name = name;
    }

    // Setter to update user phone number
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Return user role
    public String getRole() {
        return "User";
    }
}
