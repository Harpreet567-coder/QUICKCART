package quickkart.thread;

import quickkart.exception.OrderException;
import quickkart.model.DeliveryPartner;
import quickkart.model.Picker;
import quickkart.service.DeliveryService;
import quickkart.service.OrderService;
import quickkart.service.PickerService;
import java.util.function.Consumer;

/**
 * Runs one order through PLACED -> PROCESSING -> PICKING -> PACKED ->
 * OUT_FOR_DELIVERY -> DELIVERED on a background thread.
 * Every status change is an atomic compare-and-set in the database, so if the
 * order is cancelled meanwhile, the workflow stops instead of overwriting it.
 */
public class OrderWorkflowTask implements Runnable {

    private final int orderId;
    private final OrderService orders;
    private final PickerService pickers;
    private final DeliveryService delivery;
    private final Consumer<String> listener;
    private final long stepDelayMs;

    public OrderWorkflowTask(int orderId, OrderService orders, PickerService pickers,
                             DeliveryService delivery, Consumer<String> listener, long stepDelayMs) {
        this.orderId = orderId;
        this.orders = orders;
        this.pickers = pickers;
        this.delivery = delivery;
        this.listener = listener;
        this.stepDelayMs = stepDelayMs;
    }

    @Override
    public void run() {
        Picker picker = null;
        DeliveryPartner partner = null;
        try {
            if (!step("PLACED", "PROCESSING")) return;
            Thread.sleep(stepDelayMs);

            picker = waitForPicker();
            if (picker == null) { say("No picker free - order stays PROCESSING."); return; }
            if (!step("PROCESSING", "PICKING")) return;
            say("Picker " + picker.getName() + " is picking the order.");
            Thread.sleep(stepDelayMs);

            if (!step("PICKING", "PACKED")) return;
            pickers.release(picker);
            picker = null;
            Thread.sleep(stepDelayMs);

            partner = waitForPartner();
            if (partner == null) { say("No delivery partner free - order stays PACKED."); return; }
            if (!step("PACKED", "OUT_FOR_DELIVERY")) return;
            say("Partner " + partner.getName() + " is out for delivery.");
            Thread.sleep(stepDelayMs);

            step("OUT_FOR_DELIVERY", "DELIVERED");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();          // keep the interrupt flag
            say("Workflow interrupted.");
        } catch (OrderException e) {
            say("Workflow error: " + e.getMessage());
        } finally {
            pickers.release(picker);                      // always free the staff
            delivery.release(partner);
        }
    }

    private boolean step(String from, String to) throws OrderException {
        boolean ok = orders.advanceStatus(orderId, from, to);
        say(ok ? "Order QK-" + orderId + ": " + from + " -> " + to
               : "Order QK-" + orderId + " is no longer " + from + " (cancelled or already processed). Stopped.");
        return ok;
    }

    private Picker waitForPicker() throws InterruptedException {
        for (int i = 0; i < 20; i++) {
            Picker p = pickers.assignPicker();
            if (p != null) return p;
            Thread.sleep(250);
        }
        return null;
    }

    private DeliveryPartner waitForPartner() throws InterruptedException {
        for (int i = 0; i < 20; i++) {
            DeliveryPartner p = delivery.assignPartner();
            if (p != null) return p;
            Thread.sleep(250);
        }
        return null;
    }

    private void say(String message) {
        String line = "[" + Thread.currentThread().getName() + "] " + message;
        System.out.println(line);
        if (listener != null) listener.accept(message);
    }
}
