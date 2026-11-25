package quickkart.model;
public abstract class Employee extends User {
    private double salary;
    public Employee(int id,String name,String phone,double salary){ super(id,name,phone); this.salary=salary; }
    public double getSalary(){ return salary; }
    public abstract String getWorkDescription();
}
