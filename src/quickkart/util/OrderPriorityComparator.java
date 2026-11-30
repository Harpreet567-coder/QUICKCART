package quickkart.util;

import quickkart.model.GroceryOrder;

import java.util.Comparator;

public class OrderPriorityComparator implements Comparator<GroceryOrder> {

    @Override
    public int compare(GroceryOrder a, GroceryOrder b) {

        return Integer.compare(a.getId(), b.getId());
    }
}