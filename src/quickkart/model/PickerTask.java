package quickkart.model;
public class PickerTask {
    private int orderId;
    private int pickerId;
    public PickerTask(int orderId,int pickerId){ this.orderId=orderId; this.pickerId=pickerId; }
    public int getOrderId(){ return orderId; }
    public int getPickerId(){ return pickerId; }
}
