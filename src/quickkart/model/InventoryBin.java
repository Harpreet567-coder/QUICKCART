package quickkart.model;
public class InventoryBin {
    private int aisle;
    private int bin;
    private int productId;
    private int quantity;
    public InventoryBin(int aisle,int bin,int productId,int quantity){ this.aisle=aisle; this.bin=bin; this.productId=productId; this.quantity=quantity; }
    public int getAisle(){ return aisle; }
    public int getBin(){ return bin; }
    public int getProductId(){ return productId; }
    public int getQuantity(){ return quantity; }
    public void setQuantity(int quantity){ this.quantity=quantity; }
}
