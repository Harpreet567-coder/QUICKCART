
package quickkart.service;

import quickkart.dao.EmployeeDAO;
import quickkart.model.*;
import java.sql.SQLException;
import java.util.*;

public class DeliveryService implements Assignable<DeliveryTask> {

    private final PriorityQueue<DeliveryPartner> partnerQueue =
            new PriorityQueue<DeliveryPartner>(new Comparator<DeliveryPartner>() {

                @Override
                public int compare(DeliveryPartner a, DeliveryPartner b) {
                    return Integer.compare(a.getId(), b.getId());
                }

            });

    public synchronized void loadPartners() throws SQLException {
        partnerQueue.clear();

        for (DeliveryPartner p : new EmployeeDAO().findPartners()) {
            if (p.isAvailable()) {
                partnerQueue.offer(p);
            }
        }
    }

    /** Adds a partner directly (used by tests). */
    public synchronized void addPartner(DeliveryPartner partner) {
        partnerQueue.offer(partner);
    }

    @Override
    public synchronized boolean assign(DeliveryTask task) {
        return assignPartner() != null;
    }

    /** Takes the available partner with the lowest id. Returns null when nobody is free. */
    public synchronized DeliveryPartner assignPartner() {

        DeliveryPartner partner = partnerQueue.poll();

        if (partner != null) {
            partner.setAvailable(false);
        }

        return partner;
    }

    /** Makes the partner available again after the delivery. */
    public synchronized void release(DeliveryPartner partner) {

        if (partner == null) {
            return;
        }

        partner.setAvailable(true);
        partnerQueue.offer(partner);
    }

    public synchronized int availableCount() {
        return partnerQueue.size();
    }
}