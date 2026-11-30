package quickkart.service;

import quickkart.dao.EmployeeDAO;
import quickkart.model.*;

import java.sql.SQLException;
import java.util.*;

public class PickerService implements Assignable<PickerTask> {

    private EmployeeDAO dao = new EmployeeDAO();

    private Queue<Picker> waitingPickers = new LinkedList<Picker>();

    public void loadAvailablePickers() throws SQLException {

        waitingPickers.clear();

        for (Picker p : dao.findPickers()) {
            if (p.isAvailable()) {
                waitingPickers.offer(p);
            }
        }
    }

    @Override
    public synchronized boolean assign(PickerTask task) {

        Picker picker = waitingPickers.poll();

        if (picker == null) {
            return false;
        }

        picker.setAvailable(false);
        return true;
    }

    public int waitingCount() {
        return waitingPickers.size();
    }
}