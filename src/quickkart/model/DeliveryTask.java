package quickkart.model;
public class DeliveryTask {
    private int orderId;
    private int partnerId;
    public DeliveryTask(int orderId,int partnerId){ this.orderId=orderId; this.partnerId=partnerId; }
    public int getOrderId(){ return orderId; }
    public int getPartnerId(){ return partnerId; }
}
