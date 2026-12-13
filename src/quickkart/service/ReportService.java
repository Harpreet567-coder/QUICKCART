package quickkart.service;

import quickkart.dao.*;
import quickkart.model.GroceryOrder;
import quickkart.model.InventoryBin;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class ReportService implements Printable {

    public static final int LOW_STOCK_LIMIT = 5;

    /** Order count per status, e.g. {DELIVERED=3, PLACED=2} (sorted by status name). */
    public static Map<String, Long> statusCounts(List<GroceryOrder> orders) {

        return orders.stream().collect(
            Collectors.groupingBy(
                GroceryOrder::getStatus,
                TreeMap::new,
                Collectors.counting()
            )
        );
    }

    /** Bins with quantity <= limit, lowest stock first. */
    public static List<InventoryBin> lowStock(List<InventoryBin> bins, int limit) {

        return bins.stream()
                .filter(b -> b.getQuantity() <= limit)
                .sorted(Comparator.comparingInt(InventoryBin::getQuantity))
                .collect(Collectors.toList());
    }

    /** Total units across all bins. */
    public static int totalUnits(List<InventoryBin> bins) {

        return bins.stream()
                .mapToInt(InventoryBin::getQuantity)
                .sum();
    }

    @Override
    public String createReport() {

        try {
            List<GroceryOrder> orders = new OrderDAO().findAll();
            List<InventoryBin> bins = new InventoryDAO().findAll();

            StringBuilder b = new StringBuilder("QUICKKART SUMMARY\n");

            b.append("Products: ").append(new ProductDAO().findAll().size()).append('\n');
            b.append("Orders: ").append(orders.size()).append('\n');

            statusCounts(orders).forEach((status, count) ->
                b.append("   ").append(status).append(": ").append(count).append('\n')
            );

            b.append("Inventory bins: ").append(bins.size()).append('\n');
            b.append("Total units in stock: ").append(totalUnits(bins)).append('\n');
            b.append("Low-stock bins (<= ").append(LOW_STOCK_LIMIT).append("):\n");

            List<InventoryBin> low = lowStock(bins, LOW_STOCK_LIMIT);

            if (low.isEmpty()) {
                b.append("   none\n");
            }

            low.forEach(bin ->
                b.append("   Aisle ").append(bin.getAisle())
                 .append(" / Bin ").append(bin.getBin())
                 .append(" -> ").append(bin.getQuantity()).append(" units\n")
            );

            return b.toString();

        } catch (SQLException e) {
            return "Database report unavailable: " + e.getMessage();
        }
    }
}
