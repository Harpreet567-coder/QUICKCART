
package quickkart.model;

public class Substitution {

    private int originalProductId;
    private int replacementProductId;
    private String reason;

    // Constructor to initialize substitution details
    public Substitution(int originalProductId, int replacementProductId, String reason) {
        this.originalProductId = originalProductId;
        this.replacementProductId = replacementProductId;
        this.reason = reason;
    }

    // Getter for original product ID
    public int getOriginalProductId() {
        return originalProductId;
    }

    // Getter for replacement product ID
    public int getReplacementProductId() {
        return replacementProductId;
    }

    // Getter for substitution reason
    public String getReason() {
        return reason;
    }
}
