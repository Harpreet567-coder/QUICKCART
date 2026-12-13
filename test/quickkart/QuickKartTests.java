package quickkart;

import quickkart.exception.ValidationException;
import quickkart.model.*;
import quickkart.service.*;
import quickkart.util.*;
import java.io.File;
import java.nio.file.Files;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Simple self-contained test runner (no JUnit / database needed).
 * Run with run_tests.bat
 */
public class QuickKartTests {

    private static int passed = 0, failed = 0;

    public static void main(String[] args) throws Exception {
        test("InputValidator accepts a positive number", () ->
            check(InputValidator.positiveInteger(" 7 ", "Qty") == 7));
        test("InputValidator rejects zero", () -> expectValidationError("0"));
        test("InputValidator rejects negative", () -> expectValidationError("-4"));
        test("InputValidator rejects text", () -> expectValidationError("abc"));
        test("InputValidator rejects negative price", () -> {
            try { InputValidator.positivePrice("-1"); check(false); }
            catch (ValidationException expected) { }
        });
        test("StringUtil.clean handles null and spaces", () -> {
            check("".equals(StringUtil.clean(null)));
            check("abc".equals(StringUtil.clean("  abc ")));
        });
        test("StringUtil.orderLabel", () -> check("QK-12".equals(StringUtil.orderLabel(12))));
        test("CollectionUtil.uniqueList keeps order, removes duplicates", () ->
            check(CollectionUtil.uniqueList(Arrays.asList(3, 1, 3, 2, 1)).equals(Arrays.asList(3, 1, 2))));
        test("CollectionUtil.sort", () -> {
            List<Integer> l = new ArrayList<Integer>(Arrays.asList(5, 2, 9));
            CollectionUtil.sort(l);
            check(l.equals(Arrays.asList(2, 5, 9)));
        });
        test("GroceryOrder total = sum(quantity x price)", () -> {
            GroceryOrder o = new GroceryOrder(1, 1, "PLACED");
            o.addItem(new OrderItem(1, 2, 60.0));
            o.addItem(new OrderItem(2, 1, 35.0));
            check(Math.abs(o.getTotal() - 155.0) < 0.001);
        });
        test("Comparable / Comparator sort orders by id", () -> {
            List<GroceryOrder> l = new ArrayList<GroceryOrder>();
            l.add(new GroceryOrder(3, 1, "PLACED"));
            l.add(new GroceryOrder(1, 1, "PLACED"));
            l.add(new GroceryOrder(2, 1, "PLACED"));
            Collections.sort(l);
            check(l.get(0).getId() == 1 && l.get(2).getId() == 3);
            Collections.sort(l, new OrderPriorityComparator());
            check(l.get(1).getId() == 2);
        });
        test("ReportService.statusCounts (streams groupingBy)", () -> {
            List<GroceryOrder> l = Arrays.asList(
                new GroceryOrder(1, 1, "PLACED"), new GroceryOrder(2, 1, "DELIVERED"),
                new GroceryOrder(3, 1, "PLACED"));
            Map<String, Long> m = ReportService.statusCounts(l);
            check(m.get("PLACED") == 2L && m.get("DELIVERED") == 1L && m.size() == 2);
        });
        test("ReportService.lowStock filters and sorts", () -> {
            List<InventoryBin> bins = Arrays.asList(
                new InventoryBin(1, 1, 1, 25), new InventoryBin(1, 2, 2, 5), new InventoryBin(1, 3, 3, 2));
            List<InventoryBin> low = ReportService.lowStock(bins, 5);
            check(low.size() == 2 && low.get(0).getQuantity() == 2);
            check(ReportService.totalUnits(bins) == 32);
        });
        test("CsvExporter writes header + rows", () -> {
            File f = File.createTempFile("qk-orders", ".csv");
            f.deleteOnExit();
            CsvExporter.exportOrders(Arrays.asList(new GroceryOrder(1, 2, "PLACED")), f);
            List<String> lines = Files.readAllLines(f.toPath());
            check(lines.size() == 2);
            check("order_id,customer_id,status".equals(lines.get(0)));
            check("1,2,PLACED".equals(lines.get(1)));
        });
        test("PickerService FIFO assign / release", () -> {
            PickerService s = new PickerService();
            s.addPicker(new Picker(1, "A", "1", 1));
            check(s.assignPicker().getName().equals("A"));
            check(s.assignPicker() == null);
            Picker b = new Picker(2, "B", "2", 1);
            s.release(b);
            check(b.isAvailable() && s.waitingCount() == 1);
        });
        test("DeliveryService gives lowest id first", () -> {
            DeliveryService s = new DeliveryService();
            s.addPartner(new DeliveryPartner(9, "Z", "1", 1));
            s.addPartner(new DeliveryPartner(2, "Y", "2", 1));
            check(s.assignPartner().getId() == 2);
            check(s.availableCount() == 1);
        });
        test("Race condition check: 50 threads, 5 pickers -> exactly 5 assigned", () -> {
            final PickerService s = new PickerService();
            for (int i = 1; i <= 5; i++) s.addPicker(new Picker(i, "P" + i, "0", 1));
            final AtomicInteger got = new AtomicInteger();
            List<Thread> threads = new ArrayList<Thread>();
            for (int i = 0; i < 50; i++) {
                Thread t = new Thread(() -> { if (s.assignPicker() != null) got.incrementAndGet(); });
                threads.add(t);
                t.start();
            }
            for (Thread t : threads) t.join();
            check(got.get() == 5);
        });

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) System.exit(1);
    }

    private interface Body { void run() throws Exception; }

    private static void test(String name, Body body) {
        try { body.run(); passed++; System.out.println("PASS  " + name); }
        catch (Throwable t) { failed++; System.out.println("FAIL  " + name + "  -> " + t); }
    }

    private static void check(boolean condition) {
        if (!condition) throw new AssertionError("condition was false");
    }

    private static void expectValidationError(String input) {
        try { InputValidator.positiveInteger(input, "Qty"); throw new AssertionError("no exception for " + input); }
        catch (ValidationException expected) { }
    }
}
