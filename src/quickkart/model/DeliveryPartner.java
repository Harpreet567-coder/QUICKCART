package quickkart.model;
public class DeliveryPartner extends Employee {
    private boolean available=true;
    public DeliveryPartner(int id,String name,String phone,double salary){ super(id,name,phone,salary); }
    public boolean isAvailable(){ return available; }
    public void setAvailable(boolean value){ available=value; }
    @Override public String getWorkDescription(){ return "Delivers packed orders"; }
    @Override public String getRole(){ return "Delivery Partner"; }
}
