package quickkart.util;

import quickkart.model.GroceryOrder;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/** Writes orders to a CSV file (file handling with try-with-resources). */
public class CsvExporter {

    public static void exportOrders(List<GroceryOrder> orders, File file) throws IOException {
        try (BufferedWriter out = new BufferedWriter(new FileWriter(file))) {
            out.write("order_id,customer_id,status");
            out.newLine();
            for (GroceryOrder o : orders) {
                out.write(o.getId() + "," + o.getCustomerId() + "," + escape(o.getStatus()));
                out.newLine();
            }
        }
    }

    private static String escape(String value) {
        String v = value == null ? "" : value;
        if (v.contains(",") || v.contains("\"")) v = "\"" + v.replace("\"", "\"\"") + "\"";
        return v;
    }
}
