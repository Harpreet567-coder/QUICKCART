
package quickkart.service;

import quickkart.dao.EmployeeDAO;
import quickkart.model.*;
import java.sql.SQLException;
import java.util.*;

public class DeliveryService implements Assignable<DeliveryTask> {

    private PriorityQueue<DeliveryPartner> partnerQueue =
            new PriorityQueue<DeliveryPartner>(new Comparator<DeliveryPartner>() {

                @Override
                public int compare(DeliveryPartner a, DeliveryPartner b) {
                    return Integer.compare(a.getId(), b.getId());
                }

            });

    public void loadPartners() throws SQLException {
        partnerQueue.clear();

        for (DeliveryPartner p : new EmployeeDAO().findPartners()) {
            if (p.isAvailable()) {
                partnerQueue.offer(p);
            }
        }
    }

    @Override
    public synchronized boolean assign(DeliveryTask task) {

        DeliveryPartner partner = partnerQueue.poll();

        if (partner == null) {
            return false;
        }

        partner.setAvailable(false);
        return true;
    }

    public int availableCount() {
        return partnerQueue.size();
    }
}