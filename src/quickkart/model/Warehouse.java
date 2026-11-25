package quickkart.model;
public class Warehouse {
    private String name;
    private int aisleCount;
    private int binCount;
    public Warehouse(String name,int aisleCount,int binCount){ this.name=name; this.aisleCount=aisleCount; this.binCount=binCount; }
    public String getName(){ return name; }
    public int getAisleCount(){ return aisleCount; }
    public int getBinCount(){ return binCount; }
}
