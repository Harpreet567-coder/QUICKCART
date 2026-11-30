package quickkart.util;

import java.util.*;

public class CollectionUtil {

    // Removes duplicate values while maintaining insertion order
    public static <T> List<T> uniqueList(List<T> values) {

        LinkedHashSet<T> set = new LinkedHashSet<T>(values);

        return new ArrayList<T>(set);
    }

    // Sorts the list in natural ascending order
    public static <T extends Comparable<T>> void sort(List<T> values) {

        Collections.sort(values);
    }
}