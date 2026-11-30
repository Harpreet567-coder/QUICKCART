package quickkart.thread;

public class DeliveryWorkerThread implements Runnable {

    private int orderId;

    public DeliveryWorkerThread(int orderId) {
        this.orderId = orderId;
    }

    @Override
    public void run() {
        System.out.println("Delivery partner dispatched for order " + orderId);
    }
}