package quickkart.model;
public class Aisle {
    private int aisleNumber;
    private String category;
    public Aisle(int aisleNumber,String category){ this.aisleNumber=aisleNumber; this.category=category; }
    public int getAisleNumber(){ return aisleNumber; }
    public String getCategory(){ return category; }
}
