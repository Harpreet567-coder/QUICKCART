package quickkart.model;
public class Substitution {
    private int originalProductId;
    private int replacementProductId;
    private String reason;
    public Substitution(int originalProductId,int replacementProductId,String reason){ this.originalProductId=originalProductId; this.replacementProductId=replacementProductId; this.reason=reason; }
    public int getOriginalProductId(){ return originalProductId; }
    public int getReplacementProductId(){ return replacementProductId; }
    public String getReason(){ return reason; }
}
