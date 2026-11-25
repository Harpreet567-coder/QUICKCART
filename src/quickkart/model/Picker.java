package quickkart.model;
public class Picker extends Employee {
    private boolean available=true;
    public Picker(int id,String name,String phone,double salary){ super(id,name,phone,salary); }
    public boolean isAvailable(){ return available; }
    public void setAvailable(boolean value){ available=value; }
    @Override public String getWorkDescription(){ return "Picks and packs grocery orders"; }
    @Override public String getRole(){ return "Picker"; }
}
