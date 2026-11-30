package quickkart.thread;

public class PickerWorkerThread extends Thread {

    private String pickerName;

    public PickerWorkerThread(String pickerName) {
        this.pickerName = pickerName;
    }

    @Override
    public void run() {

        System.out.println(pickerName + " is preparing an order.");

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}