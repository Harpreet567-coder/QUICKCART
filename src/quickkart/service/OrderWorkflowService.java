package quickkart.service;

import quickkart.thread.OrderWorkflowTask;
import java.sql.SQLException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

/** Runs several orders in parallel using a fixed thread pool. */
public class OrderWorkflowService {

    private final OrderService orders = new OrderService();
    private final PickerService pickers = new PickerService();
    private final DeliveryService delivery = new DeliveryService();
    private final ExecutorService pool;
    private boolean staffLoaded = false;

    public OrderWorkflowService(int threads) {
        pool = Executors.newFixedThreadPool(threads, r -> {
            Thread t = new Thread(r, "order-worker");
            t.setDaemon(true);                 // does not block application exit
            return t;
        });
    }

    private synchronized void ensureStaffLoaded() throws SQLException {
        if (!staffLoaded) {
            pickers.loadAvailablePickers();
            delivery.loadPartners();
            staffLoaded = true;
        }
    }

    public void submit(int orderId, Consumer<String> listener) throws SQLException {
        ensureStaffLoaded();
        pool.submit(new OrderWorkflowTask(orderId, orders, pickers, delivery, listener, 1500));
    }

    public void shutdown() { pool.shutdownNow(); }
}
