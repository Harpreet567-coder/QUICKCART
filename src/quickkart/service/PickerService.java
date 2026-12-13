package quickkart.service;

import quickkart.dao.EmployeeDAO;
import quickkart.model.*;

import java.sql.SQLException;
import java.util.*;

public class PickerService implements Assignable<PickerTask> {

    private EmployeeDAO dao = new EmployeeDAO();

    private final Queue<Picker> waitingPickers = new LinkedList<Picker>();

    public synchronized void loadAvailablePickers() throws SQLException {

        waitingPickers.clear();

        for (Picker p : dao.findPickers()) {
            if (p.isAvailable()) {
                waitingPickers.offer(p);
            }
        }
    }

    /** Adds a picker directly (used by tests). */
    public synchronized void addPicker(Picker picker) {
        waitingPickers.offer(picker);
    }

    @Override
    public synchronized boolean assign(PickerTask task) {
        return assignPicker() != null;
    }

    /** Takes the next free picker (FIFO queue). Returns null when nobody is free. */
    public synchronized Picker assignPicker() {

        Picker picker = waitingPickers.poll();

        if (picker != null) {
            picker.setAvailable(false);
        }

        return picker;
    }

    /** Puts a picker back in the queue after finishing an order. */
    public synchronized void release(Picker picker) {

        if (picker == null) {
            return;
        }

        picker.setAvailable(true);
        waitingPickers.offer(picker);
    }

    public synchronized int waitingCount() {
        return waitingPickers.size();
    }
}