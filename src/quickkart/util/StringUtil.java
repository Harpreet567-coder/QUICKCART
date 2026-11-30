package quickkart.util;

public class StringUtil {

    // Removes extra spaces and handles null values
    public static String clean(String value) {

        return value == null ? "" : value.trim();
    }

    // Creates an order label using the order ID
    public static String orderLabel(int id) {

        StringBuilder b = new StringBuilder("QK-");

        b.append(id);

        return b.toString();
    }
}