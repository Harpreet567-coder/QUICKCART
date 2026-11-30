
package quickkart.model;

public abstract class Employee extends User {

    private double salary;

    // Constructor to initialize employee details
    public Employee(int id, String name, String phone, double salary) {
        super(id, name, phone);
        this.salary = salary;
    }

    // Getter for employee salary
    public double getSalary() {
        return salary;
    }

    // Abstract method to describe employee work
    public abstract String getWorkDescription();
}
