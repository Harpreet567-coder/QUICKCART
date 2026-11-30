package quickkart.thread;

import quickkart.service.OrderService;

public class OrderProcessingThread extends Thread {

    private int orderId;
    private OrderService service;

    public OrderProcessingThread(int orderId, OrderService service) {
        this.orderId = orderId;
        this.service = service;
    }

    @Override
    public void run() {

        try {
            service.changeStatus(orderId, "PROCESSING");

            Thread.sleep(300);

            service.changeStatus(orderId, "PICKING");

        } catch (Exception e) {
            System.out.println("Order processing issue: " + e.getMessage());
        }
    }
}