package quickkart.model;
import java.util.ArrayList;
import java.util.List;
public class GroceryOrder implements Comparable<GroceryOrder> {
    private int id;
    private int customerId;
    private String status;
    private List<OrderItem> items=new ArrayList<OrderItem>();
    public GroceryOrder(int id,int customerId,String status){ this.id=id; this.customerId=customerId; this.status=status; }
    public int getId(){ return id; }
    public int getCustomerId(){ return customerId; }
    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status=status; }
    public List<OrderItem> getItems(){ return items; }
    public void addItem(OrderItem item){ items.add(item); }
    public double getTotal(){ double total=0; for(OrderItem item:items) total+=item.getQuantity()*item.getUnitPrice(); return total; }
    @Override public int compareTo(GroceryOrder other){ return Integer.compare(this.id,other.id); }
}
